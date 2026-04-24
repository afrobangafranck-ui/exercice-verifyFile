void main() {

    int totalWords = 0;

    try {
        // Remplace par le chemin de ton fichier
        File file = new File("TestExercice3.txt");
        Scanner scanner = new Scanner(file);

        // Lire ligne par ligne
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();

            // Éviter les lignes vides
            if (!line.trim().isEmpty()) {
                String[] words = line.trim().split("\\s+");
                totalWords += words.length;
            }
        }

        scanner.close();

        IO.println("Nombre total de mots : " + totalWords);

    } catch (FileNotFoundException e) {
        IO.println("Fichier introuvable !");
    }
}