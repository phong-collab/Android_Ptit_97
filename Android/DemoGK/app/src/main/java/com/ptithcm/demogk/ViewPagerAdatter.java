package com.ptithcm.demogk;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

public class ViewPagerAdatter extends FragmentStatePagerAdapter {

    public ViewPagerAdatter(FragmentManager fm, int behavior) {
        super(fm, behavior);
    }

    @Override
    public int getCount() {
        return 3;
    }

    @Override
    public Fragment getItem(int position) {
        switch (position) {
            case 0:
                return new LoginFragment();
            case 1:
                return new ListViewFragment();
            case 2:
                return new GirdViewFragment();
        }
        return null;
    }
}
