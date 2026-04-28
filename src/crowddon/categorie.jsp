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
    <title>Gestion de Catégorie | CrowdDon</title>
    <!-- Tailwind CSS -->
    <link href="assets/tailwind.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <jsp:useBean id="categorieBean" scope="page" class="crowddon.categorieProcessor" />
    <jsp:setProperty name="categorieBean" property="*" />
    <% String result = categorieBean.process(); %>
</head>
<body class="bg-gray-50 min-h-screen">
    <div class="container mx-auto px-4 py-8">
        <div class="max-w-3xl mx-auto bg-white rounded-xl shadow-md overflow-hidden">
            <!-- Header -->
            <div class="bg-gradient-to-r from-amber-500 to-yellow-500 py-6 px-8 text-white">
                <div class="flex flex-col md:flex-row justify-between items-start md:items-center space-y-4 md:space-y-0">
                    <div>
                        <h1 class="text-2xl font-bold">
                            <i class="fas fa-tag mr-2"></i>Gestion de Catégorie
                        </h1>
                        <p class="text-sm opacity-90 mt-1">Création et modification des thématiques de projets</p>
                    </div>
                    <div class="flex flex-wrap gap-3">
                        <a href="categorieList.jsp" class="px-4 py-2 bg-white text-yellow-600 rounded-lg hover:bg-yellow-50 transition-colors">
                            <i class="fas fa-list mr-2"></i>Liste complète
                        </a>
                        <a href="index.html" class="px-4 py-2 bg-white bg-opacity-20 hover:bg-opacity-30 rounded-lg transition-colors">
                            <i class="fas fa-home mr-2"></i>Accueil
                        </a>
                    </div>
                </div>
            </div>

            <!-- Main Form -->
            <form method="POST" name="form1" action="categorie.jsp" class="p-8">
                <input type="hidden" name="action" value="">
                
                <!-- Form Grid -->
                <div class="space-y-6">
                    <!-- ID Field -->
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-2">
                            <i class="fas fa-fingerprint text-amber-600 mr-2"></i>Identifiant
                        </label>
                        <input type="text" name="id" value="<jsp:getProperty name="categorieBean" property="id"/>" 
                               class="w-full px-4 py-3 border border-gray-300 rounded-lg focus:ring-2 focus:ring-amber-500 focus:border-amber-500 transition-all"
                               placeholder="Généré automatiquement">
                    </div>

                    <!-- Nom Catégorie -->
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-2">
                            <i class="fas fa-tag text-amber-600 mr-2"></i>Nom de la catégorie *
                        </label>
                        <input type="text" name="nomCategorie" value="<jsp:getProperty name="categorieBean" property="nomCategorie"/>" 
                               class="w-full px-4 py-3 border border-gray-300 rounded-lg focus:ring-2 focus:ring-amber-500 focus:border-amber-500 transition-all"
                               placeholder="Ex: Environnement, Santé, Éducation..." required>
                    </div>

                    <!-- Color Picker -->
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-2">
                            <i class="fas fa-palette text-amber-600 mr-2"></i>Couleur thématique
                        </label>
                        <div class="flex space-x-3">
                            <div class="color-option w-8 h-8 rounded-full bg-amber-100 border-2 border-amber-300 cursor-pointer"></div>
                            <div class="color-option w-8 h-8 rounded-full bg-blue-100 border-2 border-transparent cursor-pointer"></div>
                            <div class="color-option w-8 h-8 rounded-full bg-green-100 border-2 border-transparent cursor-pointer"></div>
                            <div class="color-option w-8 h-8 rounded-full bg-purple-100 border-2 border-transparent cursor-pointer"></div>
                            <div class="color-option w-8 h-8 rounded-full bg-red-100 border-2 border-transparent cursor-pointer"></div>
                            <input type="hidden" name="categorieColor" value="amber">
                        </div>
                    </div>

                    <!-- Icon Picker -->
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-2">
                            <i class="fas fa-icons text-amber-600 mr-2"></i>Icône représentative
                        </label>
                        <div class="grid grid-cols-6 gap-2">
                            <div class="icon-option p-2 text-center rounded-lg border border-gray-200 cursor-pointer hover:bg-amber-50">
                                <i class="fas fa-leaf text-green-500"></i>
                            </div>
                            <div class="icon-option p-2 text-center rounded-lg border border-gray-200 cursor-pointer hover:bg-amber-50">
                                <i class="fas fa-heart text-red-500"></i>
                            </div>
                            <div class="icon-option p-2 text-center rounded-lg border border-gray-200 cursor-pointer hover:bg-amber-50">
                                <i class="fas fa-graduation-cap text-blue-500"></i>
                            </div>
                            <div class="icon-option p-2 text-center rounded-lg border border-gray-200 cursor-pointer hover:bg-amber-50">
                                <i class="fas fa-paw text-amber-500"></i>
                            </div>
                            <div class="icon-option p-2 text-center rounded-lg border border-gray-200 cursor-pointer hover:bg-amber-50">
                                <i class="fas fa-utensils text-purple-500"></i>
                            </div>
                            <div class="icon-option p-2 text-center rounded-lg border border-gray-200 cursor-pointer hover:bg-amber-50">
                                <i class="fas fa-plus"></i>
                            </div>
                            <input type="hidden" name="categorieIcon" value="tag">
                        </div>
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
                            <i class="fas fa-lightbulb text-amber-500 mr-2"></i>Bonnes pratiques
                        </h3>
                        <ul class="list-disc list-inside text-sm text-gray-600 space-y-2">
                            <li>Utilisez des noms courts et descriptifs</li>
                            <li>Choisissez une couleur distinctive</li>
                            <li>Associez une icône pertinente</li>
                            <li>Évitez les doublons</li>
                        </ul>
                    </div>
                    <div>
                        <h3 class="text-lg font-medium text-gray-800 mb-3 flex items-center">
                            <i class="fas fa-exclamation-circle text-red-500 mr-2"></i>Important
                        </h3>
                        <ul class="list-disc list-inside text-sm text-gray-600 space-y-2">
                            <li>La suppression est irréversible</li>
                            <li>Les projets associés seront déclassés</li>
                            <li>Modifications en temps réel</li>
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

    // Color selection
    document.querySelectorAll('.color-option').forEach(option => {
        option.addEventListener('click', function() {
            document.querySelectorAll('.color-option').forEach(opt => {
                opt.classList.remove('border-amber-300');
                opt.classList.add('border-transparent');
            });
            this.classList.remove('border-transparent');
            this.classList.add('border-amber-300');
            
            // Extract color from class list
            const colorClass = Array.from(this.classList).find(cls => cls.startsWith('bg-'));
            const color = colorClass ? colorClass.split('-')[1] : 'amber';
            document.querySelector('input[name="categorieColor"]').value = color;
        });
    });

    // Icon selection
    document.querySelectorAll('.icon-option').forEach(option => {
        option.addEventListener('click', function() {
            document.querySelectorAll('.icon-option').forEach(opt => {
                opt.classList.remove('bg-amber-100', 'border-amber-300');
                opt.classList.add('border-gray-200');
            });
            this.classList.remove('border-gray-200');
            this.classList.add('bg-amber-100', 'border-amber-300');
            
            const icon = this.querySelector('i').className.split(' ')[1];
            document.querySelector('input[name="categorieIcon"]').value = icon || 'tag';
        });
    });
    </script>
</body>
</html>
