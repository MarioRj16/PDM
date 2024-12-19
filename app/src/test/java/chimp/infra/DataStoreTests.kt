package chimp.infra

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import kotlinx.coroutines.ExperimentalCoroutinesApi
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import pdm.chimp.domain.UserInfo
import pdm.chimp.infra.PreferencesDataStore
import androidx.datastore.preferences.core.Preferences
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertNull
import java.time.Clock
import java.util.UUID

@OptIn(ExperimentalCoroutinesApi::class)
class DataStoreTests {

    @get:Rule
    val tmpFolder: TemporaryFolder = TemporaryFolder.builder().assureDeletion().build()

    private val testDataStore: DataStore<Preferences> =
        PreferenceDataStoreFactory.create(
            scope = TestScope(UnconfinedTestDispatcher()),
            produceFile = { tmpFolder.newFile("test.preferences_pb") }
        )

    @Test
    fun getUserInfo_returns_null_if_no_user_info_is_stored(): Unit = runTest {
        // Arrange
        val sut = PreferencesDataStore(testDataStore)
        // Act
        val userInfo = sut.getUserInfo()
        // Assert
        assertNull(userInfo)
    }

    @Test
    fun getUserInfo_returns_the_previously_stored_value(): Unit = runTest {
        // Arrange
        val sut = PreferencesDataStore(testDataStore)
        val userInfo = UserInfo(UUID.randomUUID().toString(), Clock.systemUTC().toString())
        sut.setUserInfo(userInfo)
        val expected = userInfo
        // Act
        val result = sut.getUserInfo()
        // Assert
        assertEquals(expected, result)
    }
}