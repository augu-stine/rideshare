from django.urls import path
from . import views
from django.conf import settings
from django.conf.urls.static import static
urlpatterns = [

    path('', views.login, name='login'),
    path('logout/', views.signout, name='logout'),
    path('dashboard/', views.dashboard, name='dashboard'),

    path('driver_accept/<int:id>', views.driver_accept, name='driver_accept'),
    path('driver_reject/<int:id>/', views.driver_reject, name='driver_reject'),

    path('family/', views.family, name='family'),
    path('family_accept/<int:id>', views.family_accept, name='family_accept'),
    path('family_reject/<int:id>/', views.family_reject, name='family_reject'),

    path('rider/', views.rider, name='rider'),
    path('rider_accept/<int:id>', views.rider_accept, name='rider_accept'),
    path('rider_reject/<int:id>/', views.rider_reject, name='rider_reject'),

    path('seeker/', views.seeker, name='seeker'),
    path('seeker_accept/<int:id>/', views.seeker_accept, name='seeker_accept'),
    path('seeker_reject/<int:id>/', views.seeker_reject, name='seeker_reject'),

    path('family_ride/', views.family_ride, name='family_ride'),

    path('driver_ride_req/', views.driver_ride_req, name='driver_ride_req'),

    path('ride_route/', views.ride_route, name='ride_route'),

    path('vehicles/', views.vehicles, name='vehicles'),

    path('ride_request/', views.ride_request, name='ride_request'),

    path('list_driver/', views.list_driver, name='list_driver'),
    path('list_rider/', views.list_rider, name='list_rider'),
    path('list_family/', views.list_family, name='list_family'),
    path('list_seeker/', views.list_seeker, name='list_seeker'),

    path('feedback/', views.feedback, name='feedback'),

    path('complaints/', views.complaints, name='complaints'),

    path('driver_delete/<int:id>/', views.driver_delete, name='driver_delete'),
    path('family_delete/<int:id>/', views.family_delete, name='family_delete'),
    path('rider_delete/<int:id>/', views.rider_delete, name='rider_delete'),
    path('seeker_delete/<int:id>/', views.seeker_delete, name='seeker_delete'),


    path('reply-complaint/<int:id>/', views.reply_complaint, name='reply_complaint'),



]+ static(settings.MEDIA_URL, document_root=settings.MEDIA_ROOT)