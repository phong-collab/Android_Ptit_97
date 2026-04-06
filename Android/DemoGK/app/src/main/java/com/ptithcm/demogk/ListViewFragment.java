package com.ptithcm.demogk;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import java.util.ArrayList;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ListViewFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ListViewFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;
    ListView lvCity;
    ArrayList<City> cityArrayList = new ArrayList<>();
    CityAdatter cityAdatter;

    public ListViewFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment ListViewFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static ListViewFragment newInstance(String param1, String param2) {
        ListViewFragment fragment = new ListViewFragment();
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
        View v = inflater.inflate(R.layout.fragment_list_view, container, false);
        lvCity = v.findViewById(R.id.lvCity);
        cityArrayList.add(new City("Hà Nội", R.drawable.hanoi, "https://vi.wikipedia.org/wiki/H%C3%A0_N%E1%BB%99i"));
        cityArrayList.add(new City("Hồ Chí Minh", R.drawable.hcm, "https://vi.wikipedia.org/wiki/H%E1%BB%93_Ch%C3%AD_Minh"));
        cityArrayList.add(new City("Đà Nẵng", R.drawable.danang, "https://vi.wikipedia.org/wiki/%C4%90%C3%A0_N%E1%BA%B5ng"));
        cityAdatter = new CityAdatter(getActivity(), R.layout.row_of_list, cityArrayList);
        lvCity.setAdapter(cityAdatter);
        return v;
    }
}