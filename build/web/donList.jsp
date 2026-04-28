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
    <style>
        .donation-row:hover {
            transform: translateY(-2px);
            box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.1);
        }
    </style>
</head>
<body class="bg-gray-50 min-h-screen">
    <div class="container mx-auto px-4 py-8">
        <div class="max-w-5xl mx-auto bg-white rounded-xl shadow-md overflow-hidden">
            <!-- Header -->
            <div class="bg-gradient-to-r from-purple-500 to-indigo-600 py-6 px-8 text-white">
                <div class="flex flex-col md:flex-row justify-between items-start md:items-center space-y-4 md:space-y-0">
                    <div>
                        <h1 class="text-2xl font-bold">
                            <i class="fas fa-hand-holding-heart mr-2"></i>Gestion des Dons
                        </h1>
                        <p class="text-sm opacity-90 mt-1">Historique complet des dons</p>
                    </div>
                    <div class="flex flex-wrap gap-3">
                        <a href="don.jsp" class="px-4 py-2 bg-white text-purple-600 rounded-lg hover:bg-purple-50 transition-colors">
                            <i class="fas fa-plus-circle mr-2"></i>Nouveau don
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
                                    <i class="fas fa-coins mr-1"></i> Montant
                                </th>
                                <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                                    <i class="fas fa-calendar-day mr-1"></i> Date
                                </th>
                                <th scope="col" class="px-6 py-3 text-right text-xs font-medium text-gray-500 uppercase tracking-wider">
                                    Actions
                                </th>
                            </tr>
                        </thead>
                        <tbody class="bg-white divide-y divide-gray-200">
                            <%
                            crowddon.don[] dons = crowddon.donDAO.listDonByQuery(null, null);
                            for(int i = 0; i < dons.length; i++) {
                            %>
                            <tr class="hover:bg-gray-50 transition-colors">
                                <td class="px-6 py-4 whitespace-nowrap text-sm font-medium text-gray-900">
                                    #<%= dons[i].getORMID() %>
                                </td>
                                <td class="px-6 py-4 whitespace-nowrap text-sm font-semibold text-green-600">
                                    <%= dons[i].getMontant() %> Ariary
                                </td>
                                <td class="px-6 py-4 whitespace-nowrap text-sm text-gray-500">
                                    <i class="far fa-calendar mr-2"></i><%= dons[i].getDateDon() %>
                                </td>
                                <td class="px-6 py-4 whitespace-nowrap text-right text-sm font-medium">
                                    <div class="flex justify-end space-x-3">
                                        <a href="don.jsp?action=search&id=<%= dons[i].getORMID() %>" 
                                           class="text-blue-600 hover:text-blue-900 px-3 py-1 rounded-lg hover:bg-blue-50 transition-colors">
                                            <i class="fas fa-edit mr-1"></i>Modifier
                                        </a>
                                        <a href="don.jsp?action=delete&id=<%= dons[i].getORMID() %>" 
                                           class="text-red-600 hover:text-red-900 px-3 py-1 rounded-lg hover:bg-red-50 transition-colors"
                                           onclick="return confirm('Supprimer ce don? Cette action est irréversible.')">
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
                <% if (dons.length == 0) { %>
                <div class="text-center py-12">
                    <div class="mx-auto w-24 h-24 bg-purple-100 rounded-full flex items-center justify-center mb-4">
                        <i class="fas fa-hand-holding-heart text-3xl text-purple-600"></i>
                    </div>
                    <h3 class="text-lg font-medium text-gray-900 mb-1">Aucun don enregistré</h3>
                    <p class="text-gray-500 mb-6">Les dons apparaîtront ici lorsqu'ils seront effectués</p>
                    <a href="don.jsp" class="inline-flex items-center px-6 py-3 bg-purple-500 text-white rounded-lg hover:bg-purple-600 transition-colors">
                        <i class="fas fa-plus-circle mr-2"></i> Enregistrer un don
                    </a>
                </div>
                <% } %>
            </div>

            <!-- Footer -->
            <div class="bg-gray-50 px-6 py-4 border-t border-gray-200 text-sm text-gray-500">
                <div class="flex flex-col md:flex-row justify-between items-center">
                    <p>Total dons: <span class="font-medium"><%= dons.length %></span></p>
                    <div class="mt-2 md:mt-0">
                        <a href="#" class="hover:text-green-600"><i class="fas fa-sync-alt mr-1"></i> Actualiser</a>
                    </div>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
