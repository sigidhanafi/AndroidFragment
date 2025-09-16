package com.example.myshop

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.myshop.databinding.FragmentCheckoutBinding


/**
 * A simple [Fragment] subclass.
 * Use the [CheckoutFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class CheckoutFragment : Fragment() {

    // bikin variable binding
    private var _binding: FragmentCheckoutBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // set content view
        _binding = FragmentCheckoutBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        with(binding) {
            // get argumen yang dikirim dari home
            val args: CheckoutFragmentArgs by navArgs()
            var productName = args.productName
            // tampilkan di UI
            txtProductName.text = productName

            // ketika address di klik, navigasi ke address fragment
            edtAddress.setOnClickListener {
                // bikin action
                val action = CheckoutFragmentDirections.actionCheckoutFragmentToAddressFragment()
                // find navigation & navigate action
                findNavController().navigate(action)
            }

            // handle button selesai
            btnDone.setOnClickListener {
                findNavController().navigateUp()
            }

            // ambil data yang dikirim oleh navigasi sebelumnya
            findNavController()
                .currentBackStackEntry?.savedStateHandle?.let { handle ->
                    // ambil data, lalu update edtAddress
                    handle.getLiveData<String>("address")
                        .observe(viewLifecycleOwner) { res ->
                            edtAddress.setText(res)
                        }
                }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        // set to null, agar di destroy di memory
        _binding = null
    }

}