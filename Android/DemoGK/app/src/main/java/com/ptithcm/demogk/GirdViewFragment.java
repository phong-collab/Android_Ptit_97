package com.ptithcm.demogk;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;

import java.util.ArrayList;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link GirdViewFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class GirdViewFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;
    ArrayList<Hinh> listHinh;
    HinhAdater hinhAdater;
    GridView gridView;


    public GirdViewFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment GirdViewFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static GirdViewFragment newInstance(String param1, String param2) {
        GirdViewFragment fragment = new GirdViewFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_gird_view, container, false);
        gridView = v.findViewById(R.id.gvHinhAnh);
        listHinh = new ArrayList<>();

        listHinh.add(new Hinh(R.drawable.hanoi, "Hình 1"));
        listHinh.add(new Hinh(R.drawable.hue, "Hình 2"));
        listHinh.add(new Hinh(R.drawable.danang, "Hình 3"));
        listHinh.add(new Hinh(R.drawable.hcm, "Hình 4"));

        hinhAdater = new HinhAdater(getActivity(), R.layout.row_of_gird, listHinh);

        gridView.setAdapter(hinhAdater);


        return v;


    }
}