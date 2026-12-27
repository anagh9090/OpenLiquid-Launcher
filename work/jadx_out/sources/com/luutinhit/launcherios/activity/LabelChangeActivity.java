package com.luutinhit.launcherios.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.editscreen.SmoothButton;
import com.luutinhit.launcher6.util.RealTimeBlurView;
import h4.C1794a;
import java.util.ArrayList;
import o4.CallableC1990a;
import o4.RunnableC1991b;
import r0.AbstractC2049D;
import t4.AbstractC2142f;

/* loaded from: classes.dex */
public class LabelChangeActivity extends BaseActivity {

    /* renamed from: O, reason: collision with root package name */
    public static final /* synthetic */ int f19800O = 0;

    /* renamed from: K, reason: collision with root package name */
    public LinearLayout f19801K;

    /* renamed from: L, reason: collision with root package name */
    public int f19802L;

    /* renamed from: M, reason: collision with root package name */
    public final C1794a f19803M = new C1794a(0);

    /* renamed from: N, reason: collision with root package name */
    public E3.p f19804N;

    public final void L(final int i6, final String str, final String str2) {
        int i7;
        if (!isFinishing() && !isDestroyed()) {
            try {
                View inflate = getLayoutInflater().inflate(R.layout.dialog_change_label, (ViewGroup) null);
                LinearLayoutRound linearLayoutRound = (LinearLayoutRound) inflate.findViewById(R.id.dialog_root);
                TextView textView = (TextView) inflate.findViewById(R.id.title);
                LinearLayoutRound linearLayoutRound2 = (LinearLayoutRound) inflate.findViewById(R.id.input_label_container);
                final AppCompatEditText appCompatEditText = (AppCompatEditText) inflate.findViewById(R.id.ed_label);
                SmoothButton smoothButton = (SmoothButton) inflate.findViewById(R.id.bt_cancel);
                SmoothButton smoothButton2 = (SmoothButton) inflate.findViewById(R.id.bt_ok);
                boolean F4 = com.bumptech.glide.d.F(this);
                com.bumptech.glide.d.a0(linearLayoutRound, F4);
                com.bumptech.glide.d.f0(textView, F4);
                com.bumptech.glide.d.b0(linearLayoutRound2, appCompatEditText, F4);
                com.bumptech.glide.d.X(smoothButton, F4);
                com.bumptech.glide.d.d0(smoothButton2, F4);
                appCompatEditText.setText(str2);
                if (str2 != null) {
                    i7 = str2.length();
                } else {
                    i7 = 0;
                }
                appCompatEditText.setSelection(i7);
                E1.h hVar = new E1.h(this);
                androidx.appcompat.app.d dVar = (androidx.appcompat.app.d) hVar.f1071l;
                dVar.f4885k = inflate;
                dVar.f4881f = true;
                final androidx.appcompat.app.h f6 = hVar.f();
                com.bumptech.glide.d.M(f6);
                smoothButton.setOnClickListener(new ViewOnClickListenerC1681d(f6, 2));
                smoothButton2.setOnClickListener(new View.OnClickListener() { // from class: com.luutinhit.launcherios.activity.t
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i8;
                        int i9 = LabelChangeActivity.f19800O;
                        LabelChangeActivity labelChangeActivity = LabelChangeActivity.this;
                        labelChangeActivity.getClass();
                        String trim = String.valueOf(appCompatEditText.getText()).trim();
                        if (!trim.isEmpty() && !trim.equals(str2)) {
                            E3.p pVar = labelChangeActivity.f19804N;
                            ArrayList arrayList = pVar.f1167o;
                            if (arrayList != null && (i8 = i6) >= 0 && i8 < arrayList.size()) {
                                ((J3.a) pVar.f1167o.get(i8)).f1795c = trim;
                                pVar.g(i8);
                            }
                            labelChangeActivity.F();
                            Intent intent = new Intent("com.luutinhit.launcherios.ACTION_UPDATE_LABEL");
                            intent.putExtra("EXTRA_COMPONENT_NAME", str);
                            intent.putExtra("EXTRA_APP_LABEL", trim);
                            intent.setPackage(labelChangeActivity.getPackageName());
                            labelChangeActivity.sendBroadcast(intent);
                        }
                        f6.dismiss();
                    }
                });
                f6.show();
                com.bumptech.glide.d.b(f6, this, true);
                appCompatEditText.requestFocus();
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v7, types: [r0.D, E3.p] */
    @Override // com.luutinhit.launcherios.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i6;
        super.onCreate(bundle);
        setContentView(R.layout.activity_change_label);
        K(R.string.change_name);
        RealTimeBlurView realTimeBlurView = (RealTimeBlurView) findViewById(R.id.blurring_view);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.list_apps);
        int i7 = 0;
        recyclerView.setNestedScrollingEnabled(false);
        this.f19801K = (LinearLayout) findViewById(R.id.progress_layout);
        this.f19802L = getResources().getDimensionPixelSize(R.dimen.item_hidden_app_size);
        int i8 = 1;
        J(realTimeBlurView, findViewById(R.id.blur_source), recyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        linearLayoutManager.e1(1);
        recyclerView.setHasFixedSize(true);
        recyclerView.setItemViewCacheSize(20);
        recyclerView.setLayoutManager(linearLayoutManager);
        ?? abstractC2049D = new AbstractC2049D();
        this.f19804N = abstractC2049D;
        recyclerView.setAdapter(abstractC2049D);
        this.f19804N.f1166n = this;
        boolean F4 = com.bumptech.glide.d.F(this);
        H(findViewById(R.id.root_layout), !F4);
        I(F4);
        View findViewById = findViewById(R.id.blur_source);
        if (findViewById != null) {
            if (F4) {
                i6 = R.color.activity_background_dark;
            } else {
                i6 = R.color.activity_background;
            }
            findViewById.setBackgroundColor(android.support.v4.media.session.i.l(this, i6));
        }
        E3.p pVar = this.f19804N;
        if (pVar != null && pVar.f1168p != F4) {
            pVar.f1168p = F4;
            pVar.f1169q = false;
            pVar.f();
        }
        this.f19801K.setVisibility(0);
        try {
            new CallableC1990a(new CallableC1679b(this, i8)).T(AbstractC2142f.f24195b).R(new RunnableC1991b(new u(i7, this), g4.b.a(), 0));
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            throw Up.h(th, "subscribeActual failed", th);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        this.f19803M.d();
        super.onDestroy();
    }
}
