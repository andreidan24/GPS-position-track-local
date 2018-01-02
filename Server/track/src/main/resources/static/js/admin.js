(function($){
  $(function(){
    $('#submit-admin-login').click(function() {
        event.preventDefault();
        var user = $('#admin-user').val();
        var pass = $('#admin-pass').val();
        var sendData = new FormData();
        sendData.append('user', user);
        sendData.append('pass', pass);
        $.ajax({
            type: "POST",
            url: "/admin",
            processData: false,
            contentType: false,
            data: sendData,
            success: function (success) {
                window.location.replace(success);
            },
            error: function (error) {
                console.log(error);
            }
        });
    });
  }); // end of document ready
})(jQuery); // end of jQuery name space
