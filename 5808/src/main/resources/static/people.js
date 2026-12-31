angular.module("peopleApp", [])
  .factory("peopleService", ["$http", function ($http) {
    return {
      all: function () {
        return $http.get("api/people", { timeout: 10000 }).then(function (answer) {
          return answer.data;
        });
      }
    };
  }])
  .controller("PeopleController", ["$scope", "peopleService", function ($scope, peopleService) {
    $scope.load = function () {
      $scope.busy = true;
      $scope.problem = "";
      peopleService.all().then(function (people) {
        $scope.people = people;
      }).catch(function () {
        $scope.problem = "The list could not be loaded. Please try again.";
      }).finally(function () {
        $scope.busy = false;
      });
    };
    $scope.load();
  }]);