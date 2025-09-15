package com.mycompany.gestioninventariojava1;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MenuPrincipalTest {

   
    private final InputStream systemInOriginal = System.in;
    private final PrintStream systemOutOriginal = System.out;

   
    private ByteArrayOutputStream outContent;

    @BeforeEach
    public void setUpStreams() {
        
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    public void restoreStreams() {
        
        System.setIn(systemInOriginal);
        System.setOut(systemOutOriginal);
    }
    
    @Test
    public void testAgregarProductoYListarFlujoCompleto() {
    // 1. Preparamos la entrada simulada del usuario.
    
    String simulatedInput = "1" + System.lineSeparator() +
                            "P99" + System.lineSeparator() +
                            "Teclado Gamer" + System.lineSeparator() +
                            "RGB Mecánico" + System.lineSeparator() +
                            "75000" + System.lineSeparator() +
                            "15" + System.lineSeparator() +
                            "4" + System.lineSeparator() +
                            "0" + System.lineSeparator();

    // 2. Redirigimos System.in para usar nuestra entrada simulada
    InputStream in = new ByteArrayInputStream(simulatedInput.getBytes());
    System.setIn(in);

    // 3. Ejecutamos el método main para iniciar el programa
    MenuPrincipal.main(new String[0]);

    // 4. Capturamos la salida completa del programa
    String output = outContent.toString();

    // 5. Realizamos las aserciones: verificamos que la salida contiene lo que esperamos
    assertTrue(output.contains("Producto agregado correctamente."), "Debería mostrar el mensaje de éxito al agregar.");
    assertTrue(output.contains("Código: P99 | Nombre: Teclado Gamer"), "La lista de productos debería contener el nuevo producto.");
    assertTrue(output.contains("Stock: 15"), "El stock del nuevo producto debería ser el correcto en la lista.");
}

   
}