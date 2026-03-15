package com.example.contactmanager.ui.contacts
import com.example.contactmanager.data.entity.ContactEntity
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.contactmanager.data.database.DatabaseProvider
import com.example.contactmanager.data.repository.ContactRepository
import com.example.contactmanager.databinding.FragmentContactsBinding
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
class ContactsFragment : Fragment() {

    private var _binding: FragmentContactsBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: ContactsViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentContactsBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val db = DatabaseProvider.getDatabase(requireContext())
        val repository = ContactRepository(db.contactDao())
        val factory = ContactsViewModelFactory(repository)

        viewModel = ViewModelProvider(this, factory)[ContactsViewModel::class.java]
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.contacts.collect { contactList ->
                println("SO LUONG CONTACT: ${contactList.size}")
            }
        }
        ContactEntity(
            fullName = "Nguyen Van A",
            phonePrimary = "0123456789",
            phoneSecondary = "0987654321",
            email = "a@gmail.com",
            company = "ABC Company",
            position = "Manager",
            address = "Ha Noi",
            avatarUri = null,
            tags = "business",
            isFavorite = false,
            createdAt = "2026-03-11",
            updatedAt = "2026-03-11",
            lastInteractionAt = null
        )
        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}