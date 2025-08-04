from django.db import models
from django.contrib.auth.models import AbstractUser, BaseUserManager
from django.utils.timezone import now


# Create your models here.

class CustomUserManager(BaseUserManager):
    def create_user(self, email, password=None, **extra_fields):
        if not email:
            raise ValueError("The Email field must be set")
        email = self.normalize_email(email)
        user = self.model(email=email, **extra_fields)
        user.set_password(password)
        user.save(using=self._db)
        return user

    def create_superuser(self, email, password=None, **extra_fields):
        extra_fields.setdefault("is_staff", True)
        extra_fields.setdefault("is_superuser", True)

        if extra_fields.get("is_staff") is not True:
            raise ValueError("Superuser must have is_staff=True.")
        if extra_fields.get("is_superuser") is not True:
            raise ValueError("Superuser must have is_superuser=True.")

        return self.create_user(email, password, **extra_fields)


# Custom user model
class User(AbstractUser):
    email = models.EmailField(unique=True)  
    phone = models.CharField(max_length=15, null=True, blank=True)
    fullname = models.CharField(max_length=100, null=True, blank=True)
    address = models.TextField()
    profile = models.ImageField(upload_to="profile/")
    role = models.CharField(max_length=100, null=True, blank=True)
    username = None


    objects = CustomUserManager()

    class Meta:
        db_table = 'user'

    def __str__(self):
        return self.fullname

    USERNAME_FIELD = "email"
    REQUIRED_FIELDS = []


class Driver(models.Model):
    name = models.CharField(max_length=100)
    phone = models.CharField(max_length=50)
    email = models.EmailField(max_length=100)
    aadhaar = models.CharField(max_length=50)
    licence = models.CharField(max_length=50)
    password = models.CharField(max_length=50)
    lat = models.CharField(max_length=100, default=0)
    lng = models.CharField(max_length=100, default=0)
    location = models.CharField(max_length=100, default=0)
    status = models.CharField(max_length=100)

    class Meta:
        db_table = 'tbl_driver'
        managed = False


class DriverRideRequest(models.Model):
    drive_id = models.CharField(max_length=100)
    driver_id = models.CharField(max_length=50)
    status = models.CharField(max_length=100)
    requested_at = models.CharField(max_length=50)
    updated_at = models.CharField(max_length=50)
    
    class Meta:
        db_table = 'tbl_driver_ride_request'
        managed = False


class Family(models.Model):
    name = models.CharField(max_length=100)
    phone = models.CharField(max_length=50)
    email = models.EmailField(max_length=100)
    aadhaar = models.CharField(max_length=50)
    password = models.CharField(max_length=50)
    status = models.CharField(max_length=100)
    
    class Meta:
        db_table = 'tbl_family'
        managed = False


class FamilyRide(models.Model):
    uid = models.IntegerField()
    vehicle = models.IntegerField()
    start = models.CharField(max_length=100)
    end = models.CharField(max_length=50)
    polyline = models.TextField()
    slat = models.CharField(max_length=50)
    slon  = models.CharField(max_length=50)
    elat = models.CharField(max_length=50)
    elon = models.CharField(max_length=50)
    date_time = models.CharField(max_length=50)
    price = models.CharField(max_length=50)

    class Meta:
        db_table = 'tbl_family_ride'
        managed = False


class Rider(models.Model):
    name = models.CharField(max_length=100)
    password = models.CharField(max_length=50)
    email = models.EmailField(max_length=100)
    license = models.CharField(max_length=50)
    aadhaar  = models.CharField(max_length=50)
    phone_number = models.CharField(max_length=50)
    status = models.CharField(max_length=100)

    class Meta:
        db_table = 'tbl_rider'
        managed = False


class Riders(models.Model):
    rid = models.IntegerField()
    vehicle_type = models.CharField(max_length=100)
    start = models.TextField()
    end = models.TextField()
    polyline = models.TextField()
    slat = models.CharField(max_length=50)
    slon  = models.CharField(max_length=50)
    elat = models.CharField(max_length=50)
    elon = models.CharField(max_length=50)
    date_time = models.CharField(max_length=50)
    seats = models.IntegerField()
    
    class Meta:
        db_table = 'tbl_riders'
        managed = False


class RideRequest(models.Model):
    ride_id = models.IntegerField()
    rider_id = models.IntegerField()
    seeker_id = models.IntegerField()
    start = models.CharField(max_length=100)
    end = models.CharField(max_length=100)
    slat = models.CharField(max_length=50)
    slon  = models.CharField(max_length=50)
    elat = models.CharField(max_length=50)
    elon = models.CharField(max_length=50)
    polyline = models.TextField()
    date_time = models.CharField(max_length=50)
    price = models.CharField(max_length=100)
    status = models.CharField(max_length=100)
    
    class Meta:
        db_table = 'tbl_ride_request'
        managed = False


class Route(models.Model):
    route = models.TextField()
    
    class Meta:
        db_table = 'tbl_route'
        managed = False


class Seeker(models.Model):
    name = models.CharField(max_length=100)
    email = models.EmailField(max_length=100)
    name = models.CharField(max_length=100)
    phone = models.CharField(max_length=50)
    aadhaar = models.CharField(max_length=50)
    password = models.CharField(max_length=50)
    status = models.CharField(max_length=100)
    
    class Meta:
        db_table = 'tbl_seeker'
        managed = False


class Vehicles(models.Model):
    uid = models.IntegerField()
    model_name = models.EmailField(max_length=100)
    make = models.CharField(max_length=100)
    type = models.CharField(max_length=50)
    gas = models.CharField(max_length=50)

    class Meta:
        db_table = 'tbl_vehicles'
        managed = False


class Feedback(models.Model):
    uid = models.IntegerField()
    user_type = models.CharField(max_length=100)
    feedback = models.CharField(max_length=100)

    class Meta:
        db_table = 'tbl_feedback'
        managed = False


class Complaints(models.Model):
    uid = models.IntegerField()
    user_type = models.CharField(max_length=100)
    title = models.CharField(max_length=100)
    message = models.CharField(max_length=100)
    reply = models.CharField(max_length=100)

    class Meta:
        db_table = 'tbl_complaints'
        managed = False        