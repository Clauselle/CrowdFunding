<!-- "Visual Paradigm: DO NOT MODIFY THIS FILE!"

This is an automatic generated file. It will be regenerated every time 
you generate persistence class.

Modifying its content may cause the program not work, or your work may lost.-->

<!-- Licensee: 
License Type: Purchased-->
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Gestion des Projets | CrowdDon</title>
    <!-- Tailwind CSS -->
    <link href="assets/tailwind.min.css" rel="stylesheet">
    <!-- Font Awesome -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <jsp:useBean id="projetBean" scope="page" class="crowddon.projetProcessor" />
    <jsp:setProperty name="projetBean" property="*" />
    <% String result = projetBean.process(); %>
</head>
<body class="bg-gray-50 min-h-screen">
    <div class="container mx-auto px-4 py-8">
        <div class="max-w-4xl mx-auto bg-white rounded-xl shadow-md overflow-hidden">
            <!-- Header -->
            <div class="bg-gradient-to-r from-green-600 to-emerald-600 py-6 px-8 text-white">
                <div class="flex flex-col md:flex-row justify-between items-start md:items-center space-y-4 md:space-y-0">
                    <div>
                        <h1 class="text-2xl font-bold">
                            <i class="fas fa-project-diagram mr-2"></i>Gestion des Projets
                        </h1>
                        <p class="text-sm opacity-90 mt-1">Création et suivi des projets de crowdfunding</p>
                    </div>
                    <div class="flex flex-wrap gap-3">
                        <a href="projetList.jsp" class="px-4 py-2 bg-white text-green-600 rounded-lg hover:bg-green-50 transition-colors">
                            <i class="fas fa-list mr-2"></i>Liste complète
                        </a>
                        <a href="index.html" class="px-4 py-2 bg-white bg-opacity-20 hover:bg-opacity-30 rounded-lg transition-colors">
                            <i class="fas fa-home mr-2"></i>Accueil
                        </a>
                    </div>
                </div>
            </div>

            <!-- Main Form -->
            <form method="POST" name="form1" action="projet.jsp" class="p-8">
                <input type="hidden" name="action" value="">
                
                <!-- Form Grid -->
                <div class="grid grid-cols-1 md:grid-cols-2 gap-6">
                    <!-- ID Field -->
                    <div class="md:col-span-1">
                        <label class="block text-sm font-medium text-gray-700 mb-2">
                            <i class="fas fa-fingerprint text-green-500 mr-2"></i>ID Projet *
                        </label>
                        <input type="text" name="id" value="<jsp:getProperty name="projetBean" property="id"/>" 
                               class="w-full px-4 py-3 border border-gray-300 rounded-lg focus:ring-2 focus:ring-green-500 focus:border-green-500 transition-all"
                               placeholder="ID unique" required>
                    </div>

                    <!-- Titre Field -->
                    <div class="md:col-span-1">
                        <label class="block text-sm font-medium text-gray-700 mb-2">
                            <i class="fas fa-heading text-green-500 mr-2"></i>Titre *
                        </label>
                        <input type="text" name="titre" value="<jsp:getProperty name="projetBean" property="titre"/>" 
                               class="w-full px-4 py-3 border border-gray-300 rounded-lg focus:ring-2 focus:ring-green-500 focus:border-green-500 transition-all"
                               placeholder="Titre du projet" required>
                    </div>

                    <!-- Description Field -->
                    <div class="md:col-span-2">
                        <label class="block text-sm font-medium text-gray-700 mb-2">
                            <i class="fas fa-align-left text-green-500 mr-2"></i>Description *
                        </label>
                        <textarea name="description" rows="3"
                               class="w-full px-4 py-3 border border-gray-300 rounded-lg focus:ring-2 focus:ring-green-500 focus:border-green-500 transition-all"
                               placeholder="Description détaillée du projet" required><jsp:getProperty name="projetBean" property="description"/></textarea>
                    </div>

                    <!-- Montant Cible Field -->
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-2">
                            <i class="fas fa-money-bill-wave text-green-500 mr-2"></i>Montant Cible *
                        </label>
                        <div class="relative">
                            <input type="number" name="montantCible" value="<jsp:getProperty name="projetBean" property="montantCible"/>" 
                                   class="w-full pl-10 pr-4 py-3 border border-gray-300 rounded-lg focus:ring-2 focus:ring-green-500 focus:border-green-500 transition-all"
                                   placeholder="" min="" required>
                            <span class="absolute left-3 top-3 text-gray-400">Ariary</span>
                        </div>
                    </div>

                    <!-- Statut Field -->
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-2">
                            <i class="fas fa-info-circle text-green-500 mr-2"></i>Statut *
                        </label>
                        <select name="statut" class="w-full px-4 py-3 border border-gray-300 rounded-lg focus:ring-2 focus:ring-green-500 focus:border-green-500 transition-all">
                            <option value="Actif" <%= "Actif".equals(projetBean.getStatut()) ? "selected" : "" %>>Actif</option>
                            <option value="En attente" <%= "En attente".equals(projetBean.getStatut()) ? "selected" : "" %>>En attente</option>
                            <option value="Termine" <%= "Termine".equals(projetBean.getStatut()) ? "selected" : "" %>>Terminé</option>
                        </select>
                    </div>

                    <!-- Date Début Field -->
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-2">
                            <i class="fas fa-calendar-plus text-green-500 mr-2"></i>Date Début *
                        </label>
                        <input type="date" name="dateDebut" value="<jsp:getProperty name="projetBean" property="dateDebut"/>" 
                               class="w-full px-4 py-3 border border-gray-300 rounded-lg focus:ring-2 focus:ring-green-500 focus:border-green-500 transition-all" required>
                    </div>

                    <!-- Date Fin Field -->
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-2">
                            <i class="fas fa-calendar-minus text-green-500 mr-2"></i>Date Fin *
                        </label>
                        <input type="date" name="dateFin" value="<jsp:getProperty name="projetBean" property="dateFin"/>" 
                               class="w-full px-4 py-3 border border-gray-300 rounded-lg focus:ring-2 focus:ring-green-500 focus:border-green-500 transition-all" required>
                    </div>

                    <!-- Catégorie Field -->
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-2">
                            <i class="fas fa-tag text-green-500 mr-2"></i>Catégorie *
                        </label>
                        <select name="categorie_categorieid" class="w-full px-4 py-3 border border-gray-300 rounded-lg focus:ring-2 focus:ring-green-500 focus:border-green-500 transition-all">
                            <option value="5" <%= "5".equals(projetBean.getCategorie_categorieid()) ? "selected" : "" %>>Environnement</option>
                            <option value="4" <%= "4".equals(projetBean.getCategorie_categorieid()) ? "selected" : "" %>>Santé</option>
                            <option value="3" <%= "3".equals(projetBean.getCategorie_categorieid()) ? "selected" : "" %>>Éducation</option>
                            <option value="6" <%= "6".equals(projetBean.getCategorie_categorieid()) ? "selected" : "" %>>Technologie</option>
                            <option value="9" <%= "9".equals(projetBean.getCategorie_categorieid()) ? "selected" : "" %>>Culture</option>
                            <option value="10" <%= "10".equals(projetBean.getCategorie_categorieid()) ? "selected" : "" %>>Animaux</option>
                            <option value="12" <%= "12".equals(projetBean.getCategorie_categorieid()) ? "selected" : "" %>>Innovation</option>
                            <option value="11" <%= "11".equals(projetBean.getCategorie_categorieid()) ? "selected" : "" %>>Sport</option>

                        </select>
                    </div>
                </div>

                <!-- Action Buttons -->
                <div class="mt-10 flex flex-wrap justify-between gap-4">
                    <div class="flex flex-wrap gap-3">
                        <button type="button" onclick="perform('search')" 
                                class="px-6 py-3 bg-blue-600 text-white rounded-lg hover:bg-blue-700 transition-colors flex items-center">
                            <i class="fas fa-search mr-2"></i>Rechercher
                        </button>
                        <button type="button" onclick="perform('insert')" 
                                class="px-6 py-3 bg-green-500 text-white rounded-lg hover:bg-green-600 transition-colors flex items-center">
                            <i class="fas fa-plus-circle mr-2"></i>Créer
                        </button>
                    </div>
                    <div class="flex flex-wrap gap-3">
                        <button type="button" onclick="perform('update')" 
                                class="px-6 py-3 bg-yellow-500 text-white rounded-lg hover:bg-yellow-600 transition-colors flex items-center">
                            <i class="fas fa-save mr-2"></i>Mettre à jour
                        </button>
                        <button type="button" onclick="perform('delete')" 
                                class="px-6 py-3 bg-red-600 text-white rounded-lg hover:bg-red-700 transition-colors flex items-center">
                            <i class="fas fa-trash-alt mr-2"></i>Supprimer
                        </button>
                    </div>
                    <button type="reset" 
                            class="px-6 py-3 bg-gray-200 text-gray-700 rounded-lg hover:bg-gray-300 transition-colors flex items-center">
                        <i class="fas fa-undo-alt mr-2"></i>Réinitialiser
                    </button>
                </div>
            </form>

            <!-- Result Section -->
            <% if (result != null && !result.isEmpty()) { %>
            <div class="px-8 pb-8">
                <div class="p-4 rounded-lg border <%= result.toLowerCase().contains("succès") ? "bg-green-50 border-green-200 text-green-800" : "bg-red-50 border-red-200 text-red-800" %>">
                    <div class="flex items-start">
                        <i class="fas <%= result.toLowerCase().contains("succès") ? "fa-check-circle" : "fa-exclamation-triangle" %> text-xl mt-1 mr-3"></i>
                        <div>
                            <h3 class="font-semibold">
                                <%= result.toLowerCase().contains("succès") ? "Opération réussie" : "Attention" %>
                            </h3>
                            <p class="mt-1"><%= result %></p>
                        </div>
                    </div>
                </div>
            </div>
            <% } %>

            <!-- Help Section -->
            <div class="bg-gray-50 px-8 py-6 border-t border-gray-200">
                <div class="grid grid-cols-1 md:grid-cols-2 gap-6">
                    <div>
                        <h3 class="text-lg font-medium text-gray-800 mb-3 flex items-center">
                            <i class="fas fa-lightbulb text-green-500 mr-2"></i>Conseils
                        </h3>
                        <ul class="list-disc list-inside text-sm text-gray-600 space-y-2">
                            <li>Choisissez un titre clair et attractif</li>
                            <li>Décrivez précisément votre projet</li>
                            <li>Fixez un objectif financier réaliste</li>
                        </ul>
                    </div>
                    <div>
                        <h3 class="text-lg font-medium text-gray-800 mb-3 flex items-center">
                            <i class="fas fa-exclamation-circle text-red-500 mr-2"></i>Important
                        </h3>
                        <ul class="list-disc list-inside text-sm text-gray-600 space-y-2">
                            <li>Vérifiez les dates de début et fin</li>
                            <li>La suppression est irréversible</li>
                            <li>Les champs marqués * sont obligatoires</li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <script>
    function perform(command) {
        document.form1.action.value = command;
        document.form1.submit();
        return true;
    }

    // Date validation
    document.addEventListener('DOMContentLoaded', function() {
        const dateDebut = document.querySelector('input[name="dateDebut"]');
        const dateFin = document.querySelector('input[name="dateFin"]');
        
        if(dateDebut && dateFin) {
            dateDebut.addEventListener('change', function() {
                if(dateFin.value && this.value > dateFin.value) {
                    alert('La date de début doit être antérieure à la date de fin');
                    this.value = '';
                }
            });
            
            dateFin.addEventListener('change', function() {
                if(dateDebut.value && this.value < dateDebut.value) {
                    alert('La date de fin doit être postérieure à la date de début');
                    this.value = '';
                }
            });
        }
    });
    </script>
</body>
</html>
