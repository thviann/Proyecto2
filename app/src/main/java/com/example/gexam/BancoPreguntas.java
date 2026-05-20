package com.example.gexam;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class BancoPreguntas {

    private BancoPreguntas() {
    }

    public static List<Pregunta> obtenerPorMateria(String materia, int cantidad) {
        List<Pregunta> banco = crearBanco(materia);
        Collections.shuffle(banco);
        if (cantidad >= banco.size()) {
            return new ArrayList<>(banco);
        }
        return new ArrayList<>(banco.subList(0, cantidad));
    }

    public static int totalDisponibles(String materia) {
        return crearBanco(materia).size();
    }

    private static List<Pregunta> crearBanco(String materia) {
        String clave = materia == null ? "" : materia.trim().toLowerCase();
        List<Pregunta> preguntas = new ArrayList<>();

        if (clave.contains("mate")) {
            preguntas.add(new Pregunta("¿Cuál es el resultado de 12 × 8?",
                    new String[]{"84", "96", "104", "88"}, 1));
            preguntas.add(new Pregunta("¿Cuánto es la raíz cuadrada de 144?",
                    new String[]{"10", "11", "12", "14"}, 2));
            preguntas.add(new Pregunta("¿Cuál es el valor de π aproximado?",
                    new String[]{"2.14", "3.14", "4.14", "1.14"}, 1));
            preguntas.add(new Pregunta("¿Qué fracción equivale a 0.5?",
                    new String[]{"1/4", "1/2", "2/3", "3/4"}, 1));
            preguntas.add(new Pregunta("¿Cuántos lados tiene un hexágono?",
                    new String[]{"5", "6", "7", "8"}, 1));
            preguntas.add(new Pregunta("¿Cuál es el área de un cuadrado de lado 5?",
                    new String[]{"10", "20", "25", "30"}, 2));
            preguntas.add(new Pregunta("¿Qué número es primo?",
                    new String[]{"9", "15", "17", "21"}, 2));
            preguntas.add(new Pregunta("¿Cuánto es 3² + 4²?",
                    new String[]{"12", "25", "49", "7"}, 1));
            preguntas.add(new Pregunta("¿Cuál es el perímetro de un rectángulo de 4×6?",
                    new String[]{"10", "20", "24", "48"}, 1));
            preguntas.add(new Pregunta("¿Qué porcentaje representa 1/4?",
                    new String[]{"20%", "25%", "40%", "50%"}, 1));
        } else if (clave.contains("hist")) {
            preguntas.add(new Pregunta("¿En qué año inició la Revolución Mexicana?",
                    new String[]{"1810", "1910", "1821", "1921"}, 1));
            preguntas.add(new Pregunta("¿Quién pintó el mural del Palacio Nacional?",
                    new String[]{"Orozco", "Siqueiros", "Rivera", "Tamayo"}, 2));
            preguntas.add(new Pregunta("¿Qué civilización construyó Chichén Itzá?",
                    new String[]{"Azteca", "Maya", "Olmeca", "Zapoteca"}, 1));
            preguntas.add(new Pregunta("¿Cuál fue la capital del Imperio Azteca?",
                    new String[]{"Teotihuacán", "Tenochtitlán", "Tula", "Palenque"}, 1));
            preguntas.add(new Pregunta("¿En qué año se consumó la Independencia de México?",
                    new String[]{"1810", "1821", "1910", "1867"}, 1));
            preguntas.add(new Pregunta("¿Quién fue Benito Juárez?",
                    new String[]{"Un militar", "Un presidente", "Un pintor", "Un explorador"}, 1));
            preguntas.add(new Pregunta("¿Qué tratado puso fin a la Guerra de Independencia?",
                    new String[]{"Tratado de Guadalupe Hidalgo", "Tratado de Córdoba", "Tratado de París", "Tratado de Versalles"}, 1));
            preguntas.add(new Pregunta("¿Qué movimiento social buscó la reforma agraria en 1910?",
                    new String[]{"La Reforma", "La Revolución", "El Porfiriato", "La Conquista"}, 1));
            preguntas.add(new Pregunta("¿Quién fue conocido como el Libertador de América?",
                    new String[]{"Hidalgo", "Bolívar", "Juárez", "Morelos"}, 1));
            preguntas.add(new Pregunta("¿En qué siglo llegaron los españoles a México?",
                    new String[]{"XV", "XVI", "XVII", "XVIII"}, 1));
        } else if (clave.contains("cien") || clave.contains("bio") || clave.contains("fis")) {
            preguntas.add(new Pregunta("¿Cuál es la unidad básica de la vida?",
                    new String[]{"Átomo", "Célula", "Tejido", "Órgano"}, 1));
            preguntas.add(new Pregunta("¿Qué planeta es conocido como el planeta rojo?",
                    new String[]{"Venus", "Marte", "Júpiter", "Saturno"}, 1));
            preguntas.add(new Pregunta("¿Cuál es la fórmula química del agua?",
                    new String[]{"CO₂", "H₂O", "O₂", "NaCl"}, 1));
            preguntas.add(new Pregunta("¿Qué gas absorben las plantas para la fotosíntesis?",
                    new String[]{"Oxígeno", "Nitrógeno", "Dióxido de carbono", "Hidrógeno"}, 2));
            preguntas.add(new Pregunta("¿Cuál es el órgano que bombea la sangre?",
                    new String[]{"Pulmón", "Hígado", "Corazón", "Riñón"}, 2));
            preguntas.add(new Pregunta("¿A qué estado de la materia pertenece el hielo?",
                    new String[]{"Líquido", "Sólido", "Gaseoso", "Plasma"}, 1));
            preguntas.add(new Pregunta("¿Qué fuerza mantiene los planetas en órbita?",
                    new String[]{"Magnetismo", "Gravedad", "Fricción", "Electricidad"}, 1));
            preguntas.add(new Pregunta("¿Cuántos huesos tiene aproximadamente el cuerpo humano adulto?",
                    new String[]{"106", "206", "306", "406"}, 1));
            preguntas.add(new Pregunta("¿Qué capa de la Tierra es la más externa?",
                    new String[]{"Núcleo", "Manto", "Corteza", "Litosfera interna"}, 2));
            preguntas.add(new Pregunta("¿Cuál es la velocidad de la luz en el vacío (aprox.)?",
                    new String[]{"300 m/s", "3,000 km/s", "300,000 km/s", "3,000,000 km/s"}, 2));
        } else {
            preguntas.add(new Pregunta("¿Qué es un sustantivo?",
                    new String[]{"Una acción", "Una persona, lugar o cosa", "Una cualidad", "Una unión"}, 1));
            preguntas.add(new Pregunta("¿Cuál es la capital de México?",
                    new String[]{"Guadalajara", "Monterrey", "Ciudad de México", "Puebla"}, 2));
            preguntas.add(new Pregunta("¿Cuántos continentes hay tradicionalmente?",
                    new String[]{"5", "6", "7", "8"}, 2));
            preguntas.add(new Pregunta("¿Qué idioma se habla principalmente en Brasil?",
                    new String[]{"Español", "Portugués", "Inglés", "Francés"}, 1));
            preguntas.add(new Pregunta("¿Qué significa la sigla CPU?",
                    new String[]{"Central Processing Unit", "Computer Personal Unit", "Control Program Utility", "Central Power Unit"}, 0));
            preguntas.add(new Pregunta("¿Cuál es el océano más grande?",
                    new String[]{"Atlántico", "Índico", "Pacífico", "Ártico"}, 2));
            preguntas.add(new Pregunta("¿Qué instrumento mide la temperatura?",
                    new String[]{"Barómetro", "Termómetro", "Compás", "Microscopio"}, 1));
            preguntas.add(new Pregunta("¿En qué continente está Egipto?",
                    new String[]{"Asia", "Europa", "África", "Oceanía"}, 2));
            preguntas.add(new Pregunta("¿Qué color se forma al mezclar azul y amarillo?",
                    new String[]{"Naranja", "Verde", "Morado", "Rojo"}, 1));
            preguntas.add(new Pregunta("¿Cuántos días tiene un año bisiesto?",
                    new String[]{"365", "366", "364", "367"}, 1));
        }

        return preguntas;
    }
}
