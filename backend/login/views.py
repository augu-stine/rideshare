from django.shortcuts import render, redirect, get_object_or_404
from django.contrib.auth import authenticate, login as auth_login, logout
from django.contrib import messages
from . models import *
from . forms import *
from django.contrib.auth.hashers import check_password

# # Create your views here.


def login(request):
    if request.method == "POST":
        email = request.POST.get("email")
        password = request.POST.get("pass")
        user = authenticate(email=email, password=password)
        if user is not None:
            auth_login(request, user)  
            return redirect("dashboard")

    return render(request, "login.html") 


# logout
def signout(request):
    logout(request)
    messages.success(request, "You have been logged out.")
    return redirect('login')


def dashboard(request):
    result = Driver.objects.filter(status="Pending")
    return render(request, 'driver.html', {'result': result, 'MEDIA_URL': settings.MEDIA_URL})


def driver_accept(request, id):
    driver = get_object_or_404(Driver, id=id)
    driver.status = 'Accepted'
    driver.save()
    messages.success(request, 'Registration for driver accepted successfully.')
    return redirect('dashboard')


def driver_reject(request, id):
    driver = get_object_or_404(Driver, id=id)
    driver.status = 'Rejected'
    driver.save()
    messages.success(request, 'Registration for driver rejected.')
    return redirect('dashboard')


def family(request):
    result = Family.objects.filter(status="Pending")
    return render(request, 'family.html', {'result': result, 'MEDIA_URL': settings.MEDIA_URL})


def family_accept(request, id):
    driver = get_object_or_404(Family, id=id)
    driver.status = 'Accepted'
    driver.save()
    messages.success(request, 'Registration for family accepted successfully.')
    return redirect('family')


def family_reject(request, id):
    driver = get_object_or_404(Family, id=id)
    driver.status = 'Rejected'
    driver.save()
    messages.success(request, 'Registration for family rejected.')
    return redirect('family')

from django.conf import settings


def rider(request):
    result = Rider.objects.filter(status="Pending")
    return render(request, 'rider.html', {'result': result, 'MEDIA_URL': settings.MEDIA_URL})


def rider_accept(request, id):
    driver = get_object_or_404(Rider, id=id)
    driver.status = 'Accepted'
    driver.save()
    messages.success(request, 'Registration for rider accepted successfully.')
    return redirect('rider')


def rider_reject(request, id):
    driver = get_object_or_404(Rider, id=id)
    driver.status = 'Rejected'
    driver.save()
    messages.success(request, 'Registration for rider rejected.')
    return redirect('rider')


def seeker(request):
    result = Seeker.objects.filter(status="Pending")
    return render(request, 'seeker.html', {'result': result, 'MEDIA_URL': settings.MEDIA_URL})


def seeker_accept(request, id):
    driver = get_object_or_404(Seeker, id=id)
    driver.status = 'Accepted'
    driver.save()
    messages.success(request, 'Registration for seeker accepted successfully.')
    return redirect('seeker')


def seeker_reject(request, id):
    driver = get_object_or_404(Seeker, id=id)
    driver.status = 'Rejected'
    driver.save()
    messages.success(request, 'Registration for seeker rejected.')
    return redirect('seeker')


def family_ride(request):
    result = FamilyRide.objects.all()
    vehicle = Vehicles.objects.all()
    family = Family.objects.all()
    
    for i in result:
        for j in vehicle:
            if str(i.vehicle)==str(j.id):
                i.vehicle=j.model_name 

    for i in result:
        for j in family:
            if str(i.uid)==str(j.id):
                i.uid = j.name
    return render(request, 'family_ride.html', {'result': result})


def driver_ride_req(request):
    result = DriverRideRequest.objects.all()
    driver = Driver.objects.all()
    family = FamilyRide.objects.all()
    
    for i in result:
        for j in driver:
            if str(i.driver_id)==str(j.id):
                i.driver_id=j.name 

    for i in result:
        for j in family:
            if str(i.drive_id)==str(j.id):
                i.drive_id = f"{j.start}---{j.end}"
    return render(request, 'driver_ride_req.html', {'result': result})


def ride_route(request):
    result = Riders.objects.all()
    driver = Rider.objects.all()
    
    for i in result:
        for j in driver:
            if str(i.rid)==str(j.id):
                i.rid=j.name 
    return render(request, 'ride_route.html', {'result': result})


def vehicles(request):
    result = Vehicles.objects.all()
    family = Family.objects.all()
    
    for i in result:
        for j in family:
            if str(i.uid)==str(j.id):
                i.uid=j.name 
    return render(request, 'vehicles.html', {'result': result})


def ride_request(request):
    result = RideRequest.objects.all()
    family = Seeker.objects.all()
    rider = Rider.objects.all()
    ride_route = Riders.objects.all()
    
    for i in result:
        for j in family:
            if str(i.seeker_id)==str(j.id):
                i.seeker_id=j.name
    
    for i in result:
        for j in rider:
            if str(i.rider_id)==str(j.id):
                i.rider_id=j.name
    
    for i in result:
        for j in ride_route:
            if str(i.ride_id)==str(j.id):
                i.ride_id=f"{j.start}---{j.end}"
    return render(request, 'ride_request.html', {'result': result})



def list_driver(request):
    result = Driver.objects.filter(status="Accepted")
    return render(request, 'list_driver.html', {'result': result})


def list_rider(request):
    result = Rider.objects.filter(status="Accepted")
    return render(request, 'list_rider.html', {'result': result})


def list_family(request):
    result = Family.objects.filter(status="Accepted")
    return render(request, 'list_family.html', {'result': result})


def list_seeker(request):
    result = Seeker.objects.filter(status="Accepted")
    return render(request, 'list_seeker.html', {'result': result})


def feedback(request):
    result = Feedback.objects.all()
    # result == family/rider/seeker/driver

    for i in result:
        if i.user_type == "seeker":
            i.uid = Seeker.objects.get(id=i.uid).name
        elif i.user_type == "rider":
            i.uid = Rider.objects.get(id=i.uid).name
        elif i.user_type == "family":
            i.uid = Family.objects.get(id=i.uid).name
        elif i.user_type == "driver":
            i.uid = Driver.objects.get(id=i.uid).name

    return render(request, 'view_feedback.html', {'result': result})


def complaints(request):
    result = Complaints.objects.all()
    
    for i in result:
        if i.user_type == "seeker":
            i.uid = Seeker.objects.get(id=i.uid).name
        elif i.user_type == "rider":
            i.uid = Rider.objects.get(id=i.uid).name
        elif i.user_type == "family":
            i.uid = Family.objects.get(id=i.uid).name
        elif i.user_type == "driver":
            i.uid = Driver.objects.get(id=i.uid).name

    return render(request, 'view_complaints.html', {'result': result})


def reply_complaint(request, id):
    if request.method == 'POST':
        reply_text = request.POST.get('reply')
        complaint = get_object_or_404(Complaints, id=id)
        complaint.reply = reply_text
        complaint.save(update_fields=['reply'])
        messages.success(request, 'Reply submitted successfully.')
    return redirect('complaints')


def driver_delete(request, id):
    user = get_object_or_404(Driver, id=id)
    user.delete()
    return redirect('list_driver')


def family_delete(request, id):
    user = get_object_or_404(Family, id=id)
    user.delete()
    return redirect('list_family')


def rider_delete(request, id):
    user = get_object_or_404(Rider, id=id)
    user.delete()
    return redirect('list_rider')


def seeker_delete(request, id):
    user = get_object_or_404(Seeker, id=id)
    user.delete()
    return redirect('list_seeker')