package com.luutinhit.launcher6.appslibrary;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatEditText;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.editscreen.SmoothButton;
import com.luutinhit.launcherios.activity.ProtectAppsActivity;
import w3.k0;

/* loaded from: classes.dex */
public final class y extends androidx.appcompat.app.h {

    /* renamed from: n, reason: collision with root package name */
    public final Activity f17761n;

    /* renamed from: o, reason: collision with root package name */
    public final k0 f17762o;

    /* renamed from: p, reason: collision with root package name */
    public final x f17763p;

    /* renamed from: q, reason: collision with root package name */
    public final AppCompatEditText f17764q;

    public y(Activity activity, k0 k0Var, x xVar) {
        super(activity, 0);
        this.f17761n = activity;
        this.f17762o = k0Var;
        this.f17763p = xVar;
        View inflate = LayoutInflater.from(activity).inflate(R.layout.dialog_hidden_apps_password, (ViewGroup) null);
        boolean F4 = com.bumptech.glide.d.F(activity);
        LinearLayoutRound linearLayoutRound = (LinearLayoutRound) inflate.findViewById(R.id.dialog_root);
        TextView textView = (TextView) inflate.findViewById(R.id.dialog_title);
        LinearLayoutRound linearLayoutRound2 = (LinearLayoutRound) inflate.findViewById(R.id.input_password_container);
        this.f17764q = (AppCompatEditText) inflate.findViewById(R.id.et_password);
        SmoothButton smoothButton = (SmoothButton) inflate.findViewById(R.id.btn_cancel);
        SmoothButton smoothButton2 = (SmoothButton) inflate.findViewById(R.id.btn_confirm);
        com.bumptech.glide.d.a0(linearLayoutRound, F4);
        com.bumptech.glide.d.f0(textView, F4);
        com.bumptech.glide.d.b0(linearLayoutRound2, this.f17764q, F4);
        com.bumptech.glide.d.X(smoothButton, F4);
        com.bumptech.glide.d.d0(smoothButton2, F4);
        if (textView != null) {
            textView.setText(R.string.protect_apps_password_title);
        }
        AppCompatEditText appCompatEditText = this.f17764q;
        if (appCompatEditText != null) {
            appCompatEditText.setOnEditorActionListener(new I3.h(this, 2));
        }
        if (smoothButton != null) {
            final int i6 = 0;
            smoothButton.setOnClickListener(new View.OnClickListener(this) { // from class: com.luutinhit.launcher6.appslibrary.w

                /* renamed from: l, reason: collision with root package name */
                public final /* synthetic */ y f17760l;

                {
                    this.f17760l = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i6) {
                        case 0:
                            y yVar = this.f17760l;
                            com.bumptech.glide.d.y(yVar.f17764q);
                            yVar.dismiss();
                            return;
                        default:
                            this.f17760l.g();
                            return;
                    }
                }
            });
        }
        if (smoothButton2 != null) {
            final int i7 = 1;
            smoothButton2.setOnClickListener(new View.OnClickListener(this) { // from class: com.luutinhit.launcher6.appslibrary.w

                /* renamed from: l, reason: collision with root package name */
                public final /* synthetic */ y f17760l;

                {
                    this.f17760l = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i7) {
                        case 0:
                            y yVar = this.f17760l;
                            com.bumptech.glide.d.y(yVar.f17764q);
                            yVar.dismiss();
                            return;
                        default:
                            this.f17760l.g();
                            return;
                    }
                }
            });
        }
        setOnDismissListener(new H3.b(2, this));
        setCancelable(true);
        androidx.appcompat.app.g gVar = this.f4915m;
        gVar.f4894f = inflate;
        gVar.g = false;
    }

    public static void f(Context context, x xVar) {
        Activity activity;
        k0 k0Var = new k0(context);
        try {
            if (TextUtils.isEmpty(k0Var.f("protected_apps_password"))) {
                Toast.makeText(context, R.string.protect_apps_setup_password_prompt, 1).show();
                Intent intent = new Intent(context, (Class<?>) ProtectAppsActivity.class);
                intent.addFlags(268435456);
                context.startActivity(intent);
                return;
            }
            while (true) {
                if (context instanceof ContextWrapper) {
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                } else {
                    activity = null;
                    break;
                }
            }
            if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                new y(activity, k0Var, xVar).show();
            }
        } catch (Throwable unused) {
        }
    }

    public final void g() {
        String str;
        AppCompatEditText appCompatEditText = this.f17764q;
        if (appCompatEditText == null || appCompatEditText.getText() == null) {
            str = "";
        } else {
            str = this.f17764q.getText().toString();
        }
        String f6 = this.f17762o.f("protected_apps_password");
        if (!TextUtils.isEmpty(f6) && f6.equals(str)) {
            com.bumptech.glide.d.y(this.f17764q);
            dismiss();
            x xVar = this.f17763p;
            if (xVar != null) {
                xVar.a();
                return;
            }
            return;
        }
        Toast.makeText(this.f17761n, R.string.protect_apps_wrong_password, 0).show();
        AppCompatEditText appCompatEditText2 = this.f17764q;
        if (appCompatEditText2 != null) {
            appCompatEditText2.setText("");
        }
    }

    @Override // android.app.Dialog
    public final void show() {
        super.show();
        com.bumptech.glide.d.b(this, this.f17761n, true);
        AppCompatEditText appCompatEditText = this.f17764q;
        if (appCompatEditText != null) {
            appCompatEditText.postDelayed(new I3.m(0, appCompatEditText), 80L);
        }
    }
}
