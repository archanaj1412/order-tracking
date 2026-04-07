var app = angular.module('orderApp', []);

app.controller('mainController', function($scope, $http) {
    $scope.trackOrder = function() {
        $http.get('TrackOrderServlet?orderId=' + $scope.orderId)
        .then(function(response) {
            $scope.order = response.data;
        });
    };
});
