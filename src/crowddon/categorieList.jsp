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
    <title>Gestion des Catégories | CrowdDon</title>
    <!-- Tailwind CSS -->
    <link href="assets/tailwind.min.css" rel="stylesheet">
    <!-- Font Awesome -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body class="bg-gray-50 min-h-screen">
    <div class="container mx-auto px-4 py-8">
        <div class="max-w-5xl mx-auto bg-white rounded-xl shadow-md overflow-hidden">
            <!-- Header -->
            <div class="bg-gradient-to-r from-amber-500 to-yellow-500 py-6 px-8 text-white">
                <div class="flex flex-col md:flex-row justify-between items-start md:items-center space-y-4 md:space-y-0">
                    <div>
                        <h1 class="text-2xl font-bold">
                            <i class="fas fa-tags mr-2"></i>Gestion des Catégories
                        </h1>
                        <p class="text-sm opacity-90 mt-1">Classification des projets par thématiques</p>
                    </div>
                    <div class="flex flex-wrap gap-3">
                        <a href="categorie.jsp" class="px-4 py-2 bg-white text-yellow-600 rounded-lg hover:bg-yellow-50 transition-colors">
                            <i class="fas fa-plus-circle mr-2"></i>Nouvelle catégorie
                        </a>
                        <a href="index.html" class="px-4 py-2 bg-white bg-opacity-20 hover:bg-opacity-30 rounded-lg transition-colors">
                            <i class="fas fa-home mr-2"></i>Accueil
                        </a>
                    </div>
                </div>
            </div>

            <!-- Main Content -->
            <div class="p-6">
                <!-- Table -->
                <div class="overflow-x-auto rounded-lg border border-gray-200">
                    <table class="min-w-full divide-y divide-gray-200">
                        <thead class="bg-gray-50">
                            <tr>
                                <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                                    <i class="fas fa-hashtag mr-1"></i> ID
                                </th>
                                <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                                    <i class="fas fa-tag mr-1"></i> Nom
                                </th>
                                <th scope="col" class="px-6 py-3 text-right text-xs font-medium text-gray-500 uppercase tracking-wider">
                                    Actions
                                </th>
                            </tr>
                        </thead>
                        <tbody class="bg-white divide-y divide-gray-200">
                            <%
                            crowddon.categorie[] categories = crowddon.categorieDAO.listCategorieByQuery(null, null);
                            for(int i = 0; i < categories.length; i++) {
                            %>
                            <tr class="hover:bg-gray-50 transition-colors">
                                <td class="px-6 py-4 whitespace-nowrap text-sm font-medium text-gray-900">
                                    #<%= categories[i].getORMID() %>
                                </td>
                                <td class="px-6 py-4 whitespace-nowrap">
                                    <span class="px-3 py-1 inline-flex text-xs leading-5 font-semibold rounded-full bg-amber-100 text-amber-800">
                                        <i class="fas fa-tag mr-1"></i><%= categories[i].getNomCategorie() %>
                                    </span>
                                </td>
                                <td class="px-6 py-4 whitespace-nowrap text-right text-sm font-medium">
                                    <div class="flex justify-end space-x-3">
                                        <a href="categorie.jsp?action=search&id=<%= categories[i].getORMID() %>" 
                                           class="text-blue-600 hover:text-blue-900 px-3 py-1 rounded-lg hover:bg-blue-50 transition-colors">
                                            <i class="fas fa-edit mr-1"></i>Modifier
                                        </a>
                                        <a href="categorie.jsp?action=delete&id=<%= categories[i].getORMID() %>" 
                                           class="text-red-600 hover:text-red-900 px-3 py-1 rounded-lg hover:bg-red-50 transition-colors"
                                           onclick="return confirm('Supprimer cette catégorie? Les projets associés seront déclassés.')">
                                            <i class="fas fa-trash-alt mr-1"></i>Supprimer
                                        </a>
                                    </div>
                                </td>
                            </tr>
                            <% } %>
                        </tbody>
                    </table>
                </div>

                <!-- Empty State -->
                <% if (categories.length == 0) { %>
                <div class="text-center py-12">
                    <div class="mx-auto w-24 h-24 bg-amber-100 rounded-full flex items-center justify-center mb-4">
                        <i class="fas fa-tags text-3xl text-amber-600"></i>
                    </div>
                    <h3 class="text-lg font-medium text-gray-900 mb-1">Aucune catégorie créée</h3>
                    <p class="text-gray-500 mb-6">Commencez par créer votre première catégorie</p>
                    <a href="categorie.jsp" class="inline-flex items-center px-6 py-3 bg-amber-500 text-white rounded-lg hover:bg-amber-600 transition-colors">
                        <i class="fas fa-plus-circle mr-2"></i> Nouvelle catégorie
                    </a>
                </div>
                <% } %>
            </div>

            <!-- Footer -->
            <div class="bg-gray-50 px-6 py-4 border-t border-gray-200 text-sm text-gray-500">
                <div class="flex flex-col md:flex-row justify-between items-center">
                    <p>Total catégories: <span class="font-medium"><%= categories.length %></span></p>
                    <div class="mt-2 md:mt-0">
                        <a href="#" class="hover:text-amber-600"><i class="fas fa-sync-alt mr-1"></i> Actualiser</a>
                    </div>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
