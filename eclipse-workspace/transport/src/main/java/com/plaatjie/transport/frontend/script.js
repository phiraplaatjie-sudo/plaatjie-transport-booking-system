function calculateFare() {

    let distance =
        document.getElementById("distance").value;

    let fare = distance * 5;

    document.getElementById("fare")
        .innerHTML =
        "Estimated Fare: R" + fare;
}

async function bookTrip() {

    const booking = {

        name:
        document.getElementById("name").value,

        pickup:
        document.getElementById("pickup").value,

        destination:
        document.getElementById("destination").value,

        phoneNumber:
        document.getElementById("phoneNumber").value,

        fare:
        document.getElementById("distance").value * 5,

        status:"Pending",

        bookingDate:
        new Date().toLocaleDateString()
    };

    const response =
        await fetch(
            "http://localhost:8080/bookings",
            {
                method:"POST",
                headers:{
                    "Content-Type":
                    "application/json"
                },
                body:
                JSON.stringify(booking)
            });

    if(response.ok){

        document.getElementById("message")
            .innerHTML =
            "Booking Saved Successfully";
    }
}