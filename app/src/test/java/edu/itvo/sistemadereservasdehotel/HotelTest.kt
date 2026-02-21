package edu.itvo.sistemadereservasdehotel



import models.Room
import logic.ReservationValidator
import logic.ReservationsSystem
import org.junit.Test
import org.junit.Assert.*
import models.Guest
class HotelTest {

    @Test
    fun `verificar disponibilidad y calcular costo por noches`() {
        val validador = ReservationValidator()
        val sistema = ReservationsSystem(validador)

        // 1. Usamos Room (como está en tu import)
        val hab = Room(101, "Suite", 500.0)

        // 2. Creamos el objeto Guest (como pide tu función crearReserva)
        val cliente = Guest("Jorge Alberto", "12345678")

        // 3. Pasamos el objeto 'cliente' completo
        val exito = sistema.crearReserva(cliente, hab, 4)

        assertTrue(exito)

        // 4. Buscamos la reserva en el historial del cliente (donde tu código la guarda)
        val totalReal = cliente.historialReservas.last().total
        assertEquals(2000.0, totalReal, 0.0)

        assertFalse("La habitación debe marcarse como ocupada", hab.disponible)
    }

    @Test
    fun `no debe permitir reservar una habitacion ocupada`() {
        val validador = ReservationValidator()
        val sistema = ReservationsSystem(validador)
        val hab = Room(202, "Sencilla", 300.0)

        // CORRECCIÓN: Crear objetos Guest para los clientes
        val cliente1 = Guest("Cliente 1", "DNI001")
        val cliente2 = Guest("Cliente 2", "DNI002")

        sistema.crearReserva(cliente1, hab, 1)

        // Intento de segunda reserva
        val resultado = sistema.crearReserva(cliente2, hab, 1)

        assertFalse("El sistema no debe permitir doble reserva", resultado)
    }
    @Test
    fun `cancelar reserva y liberar habitacion`() {
        val validador = ReservationValidator()
        val sistema = ReservationsSystem(validador)
        val hab = Room(202, "Sencilla", 300.0)
        val cliente = Guest("Luis", "87654321")

        sistema.crearReserva(cliente, hab, 1)
        val reservaParaCancelar = cliente.historialReservas.last()

        // Acción: Cancelar
        sistema.cancelarReserva(cliente, reservaParaCancelar)

        assertTrue("La habitación debe estar disponible nuevamente", hab.disponible)
        assertEquals(0, cliente.historialReservas.size)
    }
}