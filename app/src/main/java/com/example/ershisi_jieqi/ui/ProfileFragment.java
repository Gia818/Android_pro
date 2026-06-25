package com.example.ershisi_jieqi.ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.example.ershisi_jieqi.AboutActivity;
import com.example.ershisi_jieqi.ChangePasswordActivity;
import com.example.ershisi_jieqi.FeedbackActivity;
import com.example.ershisi_jieqi.LoginActivity;
import com.example.ershisi_jieqi.R;
import com.example.ershisi_jieqi.data.PreferenceManager;

public class ProfileFragment extends Fragment {

    private TextView tvUsername;
    private TextView itemChangePwd, itemFeedback, itemAbout, btnLogout;
    private PreferenceManager prefManager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);
        prefManager = PreferenceManager.getInstance(getContext());

        tvUsername = view.findViewById(R.id.tv_username);
        itemChangePwd = view.findViewById(R.id.item_change_pwd);
        itemFeedback = view.findViewById(R.id.item_feedback);
        itemAbout = view.findViewById(R.id.item_about);
        btnLogout = view.findViewById(R.id.btn_logout);

        tvUsername.setText(prefManager.getCurrentUsername());

        itemChangePwd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getActivity(), ChangePasswordActivity.class));
            }
        });

        itemFeedback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getActivity(), FeedbackActivity.class));
            }
        });

        itemAbout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getActivity(), AboutActivity.class));
            }
        });

        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showLogoutDialog();
            }
        });

        return view;
    }

    private void showLogoutDialog() {
        new AlertDialog.Builder(getContext())
                .setTitle("退出登录")
                .setMessage(R.string.logout_confirm)
                .setPositiveButton("确定", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        prefManager.clearLoginInfo();
                        Intent intent = new Intent(getActivity(), LoginActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                        if (getActivity() != null) {
                            getActivity().finish();
                        }
                    }
                })
                .setNegativeButton("取消", null)
                .show();
    }
}
