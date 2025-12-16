package fr.student.kotlinsample

import java.io.*

fun main() {
    val pathToCSV = "contours-des-departements-francais-issus-dopenstreetmap.csv"

    // on récupère le contenu du fichier en stream
    val file = ClassLoader.getSystemResourceAsStream(pathToCSV)?: error("CSV not found")

    // remplacé par le Elvis plus haut
    /*if (file == null) {
        throw FileNotFoundException("File not found: $pathToCSV")
        // error("CSV not found")
    }*/

    var totalSurface = 0f

    // on drop la première ligne qui contient l'entête.
    file.bufferedReader().useLines { lines ->
        lines.drop(1).forEach { line ->
            val cols = line.split(";")
            if(cols.size < 7) return@forEach;

            val department = cols[3].trim()
            val surface = cols[6].toFloatOrNull() ?: return@forEach

            println("$department : $surface m²")
            totalSurface += surface
        }
    }
    file.bufferedReader().useLines { lines -> lines.forEach {
        line ->

        if (line.trim().isEmpty()) {
            return@forEach
        }
        val cols = line.split(";")

        if(cols.size < 7) return@forEach

        // on pourrait ajouter une couche de sécurité.
        val dptName = cols[3].trim()

        // on essaie de transformer le cols[6]:str en float, si impossible, on break
        val surface = cols[6].toFloatOrNull()?:return@forEach

        totalSurface += surface
        println("$dptName:${surface}")
    }}

    File("surface.json").writeText("{\"totalSurface\":$totalSurface}")

}