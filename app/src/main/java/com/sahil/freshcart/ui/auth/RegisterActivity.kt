import com.sahil.freshcart.data.SupabaseClient
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.gotrue.providers.builtin.Email

suspend fun signUp(email: String, password: String) {
    SupabaseClient.client.auth.signUpWith(Email) {
        this.email = email
        this.password = password
    }
}