# Hotel Booking App - Android Kotlin

A modern Android hotel booking application built with Kotlin, featuring a clean MVVM architecture and Material Design components.

## Features

- **Hotel Browsing**: Browse through a list of available hotels with detailed information
- **Search Functionality**: Search hotels by name, location, or description
- **Hotel Details**: View comprehensive hotel information including amenities, pricing, and availability
- **Booking System**: Complete booking flow with guest information and date selection
- **My Bookings**: View and manage your bookings
- **Booking Cancellation**: Cancel pending or confirmed bookings

## Architecture

The app follows the MVVM (Model-View-ViewModel) architecture pattern:

- **Model**: Data classes representing hotels and bookings
- **View**: Activities and XML layouts for UI
- **ViewModel**: Manages UI-related data and business logic
- **Repository**: Handles data operations and provides a clean API to the rest of the app

## Project Structure

```
app/
├── src/main/
│   ├── java/com/example/hotelbooking/
│   │   ├── data/
│   │   │   ├── model/           # Data models (Hotel, Booking, etc.)
│   │   │   └── repository/      # Repository and data source classes
│   │   └── ui/
│   │       ├── adapter/         # RecyclerView adapters
│   │       ├── viewmodel/       # ViewModels for each screen
│   │       ├── MainActivity.kt
│   │       ├── HotelDetailsActivity.kt
│   │       ├── BookingActivity.kt
│   │       └── MyBookingsActivity.kt
│   └── res/
│       ├── layout/              # XML layouts
│       ├── values/              # Strings, colors, themes
│       └── xml/                 # Backup and data extraction rules
```

## Key Components

### Models
- **Hotel**: Represents hotel data with details like name, location, price, amenities
- **Booking**: Represents a booking with guest info, dates, and status
- **BookingRequest**: DTO for creating new bookings

### Activities
1. **MainActivity**: Displays hotel list with search functionality
2. **HotelDetailsActivity**: Shows detailed information about a selected hotel
3. **BookingActivity**: Handles the booking process with form validation
4. **MyBookingsActivity**: Lists all user bookings with cancellation option

### ViewModels
- **HotelListViewModel**: Manages hotel list and search operations
- **HotelDetailsViewModel**: Handles hotel details loading
- **BookingViewModel**: Manages booking creation
- **MyBookingsViewModel**: Handles booking list and cancellation

## Technologies Used

- **Kotlin**: Primary programming language
- **Android SDK 34**: Target Android version
- **AndroidX Libraries**: Core, AppCompat, ConstraintLayout
- **Material Components**: Modern Material Design UI components
- **View Binding**: Type-safe view access
- **LiveData**: Observable data holder for lifecycle-aware updates
- **ViewModel**: Lifecycle-aware UI data management
- **RecyclerView**: Efficient list display

## Requirements

- Android Studio Hedgehog | 2023.1.1 or later
- Minimum SDK: 24 (Android 7.0)
- Target SDK: 34 (Android 14)
- Kotlin 1.9.0 or later

## Setup and Installation

1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd TestClaudeCode
   ```

2. Open the project in Android Studio

3. Sync Gradle files and let Android Studio download dependencies

4. Run the app on an emulator or physical device

## Building the App

### Debug Build
```bash
./gradlew assembleDebug
```

### Release Build
```bash
./gradlew assembleRelease
```

## Features in Detail

### Hotel Search
- Real-time search as you type
- Searches across hotel name, location, and description
- Results update instantly

### Hotel Details
- Comprehensive hotel information
- Star rating display
- Amenities list
- Price per night
- Room availability status

### Booking Process
1. Enter guest information (name, email, phone)
2. Select check-in and check-out dates
3. Specify number of guests and rooms
4. View calculated total price
5. Confirm booking
6. Receive booking confirmation with ID

### My Bookings
- View all bookings
- Color-coded status badges (Confirmed, Pending, Cancelled, Completed)
- Cancel active bookings
- View booking details

## Data Source

The app currently uses a mock data source (`MockDataSource`) with sample hotel data. In a production environment, this would be replaced with actual API calls to a backend server.

## Future Enhancements

- Integration with real backend API
- User authentication and profiles
- Payment gateway integration
- Hotel images and photo gallery
- Map integration for hotel locations
- Reviews and ratings system
- Notifications for booking confirmations
- Filter and sort options
- Multi-language support
- Dark theme support

## License

This project is created for demonstration purposes.

## Author

Created using Android Kotlin best practices and Material Design guidelines.
