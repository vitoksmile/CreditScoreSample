## Credit Score

Sample application to display a donut view which pulls the credit score information from the specified endpoint.
The donut should display the correct value received from the endpoint and use that value to fill the outline of the donut.

<img src="readme/credit_score.png" alt="credit score" width="240"/>

### Tech stack

- Kotlin
- Jetpack Compose
- Hilt
- Kotlin Serialization
- Retrofit
- OkHttp MockWebServer
- Turbine - testing library for kotlinx.coroutines Flow
- MockK - mocking library for Kotlin

### Project structure

#### domain module

Represents the domain layer of the application which hosts `CreditScoreRepository` interface to  return `data class CreditScore` with current credit score and possible range of the score.

The repository uses `kotlinx.coroutines.Flow` to merge two data sources in the future (e.g. local  database and network). The data is wrapped by `kotlin.Result` to avoid manual exception catching in  case Flow emits errors.

#### data module

Hosts implementation of `CreditScoreRepository` interface from `domain` module and one network data  source.

Retrofit + Kotlin Serialization is used to fetch data from network. The repository's implementation  calls the API service and maps raw network model to `CreditScore` domain model.

If any error happens (e.g. no network), then `Result.Failure` will be returned from the repository.

Hilt is used as dependency injection to provide `CreditScoreRepository` implementation and all  required dependencies for network data source (API service for Retrofit, JSON serializer).

#### app module

Represents the main presentation layer of the application with `MainActivity` to host Jetpack Compose content.

In `overview` package there are few components to display the user's credit score:

- `DonutView` - Composable to display credit score and progress with few customizations (text size, colors, shape)
- `CreditScoreUiState` - represents different UI states: loading, success, failure
- `CreditScoreViewModel` - ViewModel to build UI state (calls `CreditScoreRepository` to fetch data and transforms into `CreditScoreUiState`)
- `CreditScoreScreen` - Composable to display UI state from `CreditScoreViewModel`

### Tests

In `data` module there are unit tests for Retrofit API service by using OkHttp MockWebService to verify response parsing using Kotlin Serialization and data mapping by repository.

`presentation` module has unit tests to verify building UI state by `CreditScoreViewModel`.

### Pending improvements

- Theme configuration (typography, colors, shapes)
- Dark theme
- Landscape mode
- Local database
- Use Theme tokens (colors, typography) instead of hardcoded values for DonutView
- Content scaling for DonutView based on different screen sizes / orientation
- Progress animation for DonutView

### AI

No AI was used for this sample project.