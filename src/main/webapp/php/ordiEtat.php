<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>saisie de l'état d'un ordinateur</title>
</head>

<body>
    <h2>Insertion de l'état d'un ordinateur</h2>
    <form action="http://localhost:8080/pack-info/ordiEtat" method="post">
        <label for="idOrdinateur">Sélectionnez l'ordinateur :</label>
        <select name="idOrdinateur" id="idOrdinateur" required>
            <option value="">-- Sélectionnez un ordinateur --</option>
        </select>
        <br><br>
        <label for="idEtat">Sélectionnez l'état :</label>
        <select name="idEtat" id="idEtat" required>
            <option value="">-- Sélectionner un état --</option>
            <option value="1">fonctionnel</option>
            <option value="2">en panne</option>
        </select>
        <label for="observation">Observation :</label>
        <input type="text" name="observation" id="observation">
        <label for="idTypeProbleme">Type de problème (si en panne) :</label>
        <select name="idTypeProbleme" id="idTypeProbleme">
            <option value="">-- Aucun --</option>
            <option value="1">Alimentation</option>
            <option value="2">Disque dur</option>
            <option value="3">Carte mere</option>
        </select>
        <br><br>

        <label for="dateEtat">Date :</label>
        <input type="date" name="dateEtat" id="dateEtat" required>
        <br><br>
        <button type="submit">Enregistrer</button>
    </form>
    <a href="http://localhost:8080/pack-info/ordi">Liste des ordinateurs</a>
    <script>
        fetch('http://localhost:8080/pack-info/ordi/liste')
            .then(response => response.json())
            .then(ordinateurs => {
                const select = document.getElementById('idOrdinateur');
                ordinateurs.forEach(ordinateur => {
                    const option = document.createElement('option');
                    option.value = ordinateur.id;
                    option.textContent = ordinateur.nomModele + ' - ' + ordinateur.nomMarque + '-' + ordinateur.ram + 'GB RAM - ' + ordinateur.disque + 'GB Disque - ' + ordinateur.processeur;
                    select.appendChild(option);
                });
            })
            .catch(error => {
                console.error('Erreur lors de la récupération des ordinateurs :', error);
            });
    </script>
</body>

</html>