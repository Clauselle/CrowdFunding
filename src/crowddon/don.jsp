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
    <title>Gestion des Dons | CrowdDon</title>
    <!-- Tailwind CSS -->
    <link href="assets/tailwind.min.css" rel="stylesheet">
    <!-- Font Awesome -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <jsp:useBean id="donBean" scope="page" class="crowddon.donProcessor" />
    <jsp:setProperty name="donBean" property="*" />
    <% String result = donBean.process(); %>
</head>
<body class="bg-gray-50 min-h-screen">
    <div class="container mx-auto px-4 py-8">
        <div class="max-w-3xl mx-auto bg-white rounded-xl shadow-md overflow-hidden">
            <!-- Header -->
            <div class="bg-gradient-to-r from-purple-600 to-indigo-600 py-6 px-8 text-white">
                <div class="flex flex-col md:flex-row justify-between items-start md:items-center space-y-4 md:space-y-0">
                    <div>
                        <h1 class="text-2xl font-bold">
                            <i class="fas fa-hand-holding-heart mr-2"></i>Gestion des Dons
                        </h1>
                        <p class="text-sm opacity-90 mt-1">Enregistrement et suivi des dons</p>
                    </div>
                    <div class="flex flex-wrap gap-3">
                        <a href="donList.jsp" class="px-4 py-2 bg-white text-purple-600 rounded-lg hover:bg-purple-50 transition-colors">
                            <i class="fas fa-list mr-2"></i>Liste complète
                        </a>
                        <a href="index.html" class="px-4 py-2 bg-white bg-opacity-20 hover:bg-opacity-30 rounded-lg transition-colors">
                            <i class="fas fa-home mr-2"></i>Accueil
                        </a>
                    </div>
                </div>
            </div>

            <!-- Main Form -->
            <form method="POST" name="form1" action="don.jsp" class="p-8">
                <input type="hidden" name="action" value="">
                
                <!-- Form Grid -->
                <div class="space-y-6">
                    <!-- ID Field -->
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-2">
                            <i class="fas fa-fingerprint text-purple-500 mr-2"></i>ID Don *
                        </label>
                        <input type="text" name="id" value="<jsp:getProperty name="donBean" property="id"/>" 
                               class="w-full px-4 py-3 border border-gray-300 rounded-lg focus:ring-2 focus:ring-purple-500 focus:border-purple-500 transition-all"
                               placeholder="ID unique" required>
                    </div>

                    <!-- Montant Field -->
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-2">
                            <i class="fas fa-ariary-sign text-purple-500 mr-2"></i>Montant *
                        </label>
                        <div class="relative">
                            <input type="number" name="montant" value="<jsp:getProperty name="donBean" property="montant"/>" 
                                   class="w-full pl-10 pr-4 py-3 border border-gray-300 rounded-lg focus:ring-2 focus:ring-purple-500 focus:border-purple-500 transition-all"
                                   placeholder="ex : 50000" required>
                        </div>
                    </div>

                    <!-- Date Don Field -->
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-2">
                            <i class="fas fa-calendar-alt text-purple-500 mr-2"></i>Date du Don *
                        </label>
                        <input type="date" name="dateDon" value="<jsp:getProperty name="donBean" property="dateDon"/>" 
                               class="w-full px-4 py-3 border border-gray-300 rounded-lg focus:ring-2 focus:ring-purple-500 focus:border-purple-500 transition-all" required>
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
                            <i class="fas fa-plus-circle mr-2"></i>Enregistrer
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
                            <i class="fas fa-info-circle text-purple-500 mr-2"></i>Informations
                        </h3>
                        <ul class="list-disc list-inside text-sm text-gray-600 space-y-2">
                            <li>L'ID doit être unique pour chaque don</li>
                            <li>Le montant doit être positif</li>
                            <li>La date doit être valide</li>
                        </ul>
                    </div>
                    <div>
                        <h3 class="text-lg font-medium text-gray-800 mb-3 flex items-center">
                            <i class="fas fa-exclamation-triangle text-red-500 mr-2"></i>Sécurité
                        </h3>
                        <ul class="list-disc list-inside text-sm text-gray-600 space-y-2">
                            <li>Vérifiez les informations avant validation</li>
                            <li>La suppression est définitive</li>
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

    // Date validation - ensure don date is not in the future
    document.addEventListener('DOMContentLoaded', function() {
        const dateDon = document.querySelector('input[name="dateDon"]');
        
        if(dateDon) {
            dateDon.addEventListener('change', function() {
                const today = new Date().toISOString().split('T')[0];
                if(this.value > today) {
                    alert('La date du don ne peut pas être dans le futur');
                    this.value = today;
                }
            });
        }
    });
    </script>
</body>
</html>
