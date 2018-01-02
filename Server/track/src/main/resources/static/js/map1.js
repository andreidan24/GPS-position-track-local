var points = [];
var myLatLng = {lat: 46.7693924, lng: 23.5902006};


function initializeMap() {
    $.ajax({
      url: "/get-all-points",
      success: function (data) {
        points = data;
      }
    });
    google.maps.event.addDomListener(window, 'load', createMap);
}
function createMap() {
    var map = new google.maps.Map(document.getElementById('map'), {
    zoom: 16,
    center: points[points.length-1]
    });
    for(i = 0; points.length > i; i++) {
      new google.maps.Marker({
        position: points[i],
        map: map,
        title: 'Point ' + i
      });
    }
}