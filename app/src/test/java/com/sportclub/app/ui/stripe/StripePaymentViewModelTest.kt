package com.sportclub.app.ui.stripe

import app.cash.turbine.test
import com.sportclub.app.domain.model.DomainError
import com.sportclub.app.domain.usecase.VerificarPagoUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/**
 * Tests del StripePaymentViewModel usando Turbine para Flow assertions.
 *
 * Turbine simplifica el testing de StateFlow y SharedFlow:
 *   eventos.test { ... } — suscribe y verifica en orden
 */
@OptIn(ExperimentalCoroutinesApi::class)
class StripePaymentViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private val verificarPago: VerificarPagoUseCase = mockk()
    private lateinit var viewModel: StripePaymentViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        viewModel = StripePaymentViewModel(verificarPago)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `iniciar - activa pollingActivo en uiState`() = runTest {
        coEvery { verificarPago(any(), any(), any()) } returns VerificarPagoUseCase.Output.Pendiente

        viewModel.uiState.test {
            val initial = awaitItem()
            assertFalse(initial.pollingActivo)

            viewModel.iniciar("cs_test", "socio", 42)
            testDispatcher.scheduler.advanceTimeBy(100)

            val loading = awaitItem()
            assertTrue(loading.pollingActivo)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `onDeepLinkCancelado - emite PagoCancelado`() = runTest {
        viewModel.eventos.test {
            viewModel.onDeepLinkCancelado()
            testDispatcher.scheduler.advanceUntilIdle()

            val evento = awaitItem()
            assertTrue(evento is StripePaymentEvent.PagoCancelado)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `onDeepLinkExito con pago confirmado - emite PagoExitoso`() = runTest {
        // Inicializar sesión primero
        viewModel.iniciar("cs_test", "socio", 42)

        coEvery { verificarPago("cs_test", "socio", 42) } returns
            VerificarPagoUseCase.Output.Confirmado("pi_test_123")

        viewModel.eventos.test {
            viewModel.onDeepLinkExito()
            testDispatcher.scheduler.advanceUntilIdle()

            val evento = awaitItem()
            assertTrue(evento is StripePaymentEvent.PagoExitoso)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `onWebPageStarted - actualiza webPageLoading true`() = runTest {
        viewModel.uiState.test {
            awaitItem() // estado inicial
            viewModel.onWebPageStarted()
            val estado = awaitItem()
            assertTrue(estado.webPageLoading)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `onWebPageFinished - actualiza webPageLoading false`() = runTest {
        viewModel.uiState.test {
            awaitItem()
            viewModel.onWebPageStarted()
            awaitItem()
            viewModel.onWebPageFinished()
            val estado = awaitItem()
            assertFalse(estado.webPageLoading)
            cancelAndIgnoreRemainingEvents()
        }
    }
}
