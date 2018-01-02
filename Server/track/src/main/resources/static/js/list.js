var usersList = [];
var points = [];
(function($){
  $(function(){
    initializeList();
  }); // end of document ready
})(jQuery); // end of jQuery name space

function initializeList() {
    $.ajax({
      url: "/get-all-users",
      success: function (data) {
        usersList = data;
        addUsersToList();
      },
      error: function (error) {
        console.log(error);
      }
    });
}

function addUsersToList() {
    var userListText = '';
    for(i = 0; usersList.length > i; i++) {
        userListText += '<br /><a href="#" id="user'+i+'" onclick="getMapPointsForUser(\''+ usersList[i] +'\')">'+usersList[i]+'</a>';
    }
    $(userListText).insertAfter('#emptySpace');
}

function getMapPointsForUser(user) {
    $('#map').text('');
    $.ajax({
      url: "/get-points/"+user,
      success: function (data) {
        points = data;
        createMapForUser();
      }
    });
    google.maps.event.addDomListener(window, 'load', createMapForUser);
}

function createMapForUser() {
    var map = new google.maps.Map(document.getElementById('map'), {
    zoom: 16,
    center: points[points.length - 1]
    });
    for(i = 0; points.length > i; i++) {
      new google.maps.Marker({
        position: points[i],
        map: map,
        title: 'Point ' + i
      });
    }
}