package D;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.core.NativeSecurityVault;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.editscreen.SmoothButton;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import java.lang.reflect.Method;
import m3.ViewOnClickListenerC1955c;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f759k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Activity f760l;

    public /* synthetic */ a(Activity activity, int i6) {
        this.f759k = i6;
        this.f760l = activity;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0047, code lost:
    
        if (android.text.TextUtils.isEmpty(r7) == false) goto L21;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z5;
        Object obj;
        boolean z6;
        String nativeGetDeveloperClaimReport;
        String str;
        String str2;
        Spanned fromHtml;
        VibrationEffect createOneShot;
        int i6 = 3;
        switch (this.f759k) {
            case 0:
                Activity activity = this.f760l;
                if (!activity.isFinishing()) {
                    int i7 = Build.VERSION.SDK_INT;
                    if (i7 >= 28) {
                        Class cls = g.f771a;
                        activity.recreate();
                        return;
                    }
                    Class cls2 = g.f771a;
                    if (i7 != 26 && i7 != 27) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    Method method = g.f775f;
                    if ((!z5 || method != null) && (g.e != null || g.f774d != null)) {
                        try {
                            Object obj2 = g.f773c.get(activity);
                            if (obj2 != null && (obj = g.f772b.get(activity)) != null) {
                                Application application = activity.getApplication();
                                f fVar = new f(activity);
                                application.registerActivityLifecycleCallbacks(fVar);
                                Handler handler = g.g;
                                handler.post(new A1.d(2, fVar, obj2));
                                if (i7 != 26 && i7 != 27) {
                                    z6 = false;
                                } else {
                                    z6 = true;
                                }
                                try {
                                    if (z6) {
                                        Boolean bool = Boolean.FALSE;
                                        method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                    } else {
                                        activity.recreate();
                                    }
                                    handler.post(new A1.d(i6, application, fVar));
                                    return;
                                } finally {
                                    handler.post(new A1.d(i6, application, fVar));
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    activity.recreate();
                    return;
                }
                return;
            default:
                Activity activity2 = this.f760l;
                try {
                    com.bumptech.glide.d.N(m3.n.f22910i);
                    try {
                        Vibrator vibrator = (Vibrator) activity2.getSystemService("vibrator");
                        if (vibrator != null && vibrator.hasVibrator()) {
                            if (Build.VERSION.SDK_INT >= 26) {
                                createOneShot = VibrationEffect.createOneShot(80L, -1);
                                vibrator.vibrate(createOneShot);
                            } else {
                                vibrator.vibrate(80L);
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                    boolean F4 = com.bumptech.glide.d.F(activity2);
                    String str3 = "";
                    if (NativeSecurityVault.f17965a) {
                        try {
                            nativeGetDeveloperClaimReport = NativeSecurityVault.nativeGetDeveloperClaimReport(activity2);
                            break;
                        } catch (Throwable unused3) {
                        }
                    }
                    nativeGetDeveloperClaimReport = "";
                    if (!TextUtils.isEmpty(nativeGetDeveloperClaimReport)) {
                        LinearLayoutRound linearLayoutRound = new LinearLayoutRound(activity2, null);
                        linearLayoutRound.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                        linearLayoutRound.setOrientation(1);
                        linearLayoutRound.setGravity(1);
                        int dimensionPixelSize = activity2.getResources().getDimensionPixelSize(R.dimen.smooth_dialog_padding_horizontal);
                        int dimensionPixelSize2 = activity2.getResources().getDimensionPixelSize(R.dimen.smooth_dialog_padding_top);
                        linearLayoutRound.setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
                        com.bumptech.glide.d.a0(linearLayoutRound, F4);
                        TextViewCustomFont textViewCustomFont = new TextViewCustomFont(activity2);
                        textViewCustomFont.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                        textViewCustomFont.setGravity(17);
                        if (!NativeSecurityVault.f17965a) {
                            str = "";
                        } else {
                            str = NativeSecurityVault.nativeGetDialogTitle();
                        }
                        textViewCustomFont.setText(str);
                        textViewCustomFont.setTextSize(18.0f);
                        com.bumptech.glide.d.f0(textViewCustomFont, F4);
                        ScrollView scrollView = new ScrollView(activity2);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) (activity2.getResources().getDisplayMetrics().heightPixels * 0.45f));
                        int dimensionPixelSize3 = activity2.getResources().getDimensionPixelSize(R.dimen.smooth_dialog_spacing_small);
                        layoutParams.setMargins(0, dimensionPixelSize3, 0, dimensionPixelSize3);
                        scrollView.setLayoutParams(layoutParams);
                        TextViewCustomFont textViewCustomFont2 = new TextViewCustomFont(activity2);
                        textViewCustomFont2.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                        if (Build.VERSION.SDK_INT >= 24) {
                            fromHtml = Html.fromHtml(nativeGetDeveloperClaimReport, 0);
                            textViewCustomFont2.setText(fromHtml);
                        } else {
                            textViewCustomFont2.setText(Html.fromHtml(nativeGetDeveloperClaimReport));
                        }
                        textViewCustomFont2.setTextSize(12.0f);
                        textViewCustomFont2.setLineSpacing(4.0f, 1.0f);
                        com.bumptech.glide.d.c0(textViewCustomFont2, F4);
                        textViewCustomFont2.setGravity(8388611);
                        scrollView.addView(textViewCustomFont2);
                        LinearLayout linearLayout = new LinearLayout(activity2);
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                        layoutParams2.setMargins(0, dimensionPixelSize3, 0, 0);
                        linearLayout.setLayoutParams(layoutParams2);
                        linearLayout.setOrientation(0);
                        int dimensionPixelSize4 = activity2.getResources().getDimensionPixelSize(R.dimen.smooth_dialog_button_height);
                        int dimensionPixelSize5 = activity2.getResources().getDimensionPixelSize(R.dimen.smooth_dialog_button_gap);
                        SmoothButton smoothButton = new SmoothButton(activity2, null);
                        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, dimensionPixelSize4, 1.0f);
                        layoutParams3.setMarginEnd(dimensionPixelSize5 / 2);
                        smoothButton.setLayoutParams(layoutParams3);
                        if (!NativeSecurityVault.f17965a) {
                            str2 = "";
                        } else {
                            str2 = NativeSecurityVault.nativeGetBtnCopyLabel();
                        }
                        smoothButton.setText(str2);
                        com.bumptech.glide.d.X(smoothButton, F4);
                        SmoothButton smoothButton2 = new SmoothButton(activity2, null);
                        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, dimensionPixelSize4, 1.0f);
                        layoutParams4.setMarginStart(dimensionPixelSize5 / 2);
                        smoothButton2.setLayoutParams(layoutParams4);
                        if (NativeSecurityVault.f17965a) {
                            str3 = NativeSecurityVault.nativeGetBtnSendLabel();
                        }
                        smoothButton2.setText(str3);
                        com.bumptech.glide.d.d0(smoothButton2, F4);
                        linearLayout.addView(smoothButton);
                        linearLayout.addView(smoothButton2);
                        linearLayoutRound.addView(textViewCustomFont);
                        linearLayoutRound.addView(scrollView);
                        linearLayoutRound.addView(linearLayout);
                        AlertDialog.Builder builder = new AlertDialog.Builder(activity2);
                        builder.setView(linearLayoutRound);
                        AlertDialog create = builder.create();
                        m3.n.f22910i = create;
                        com.bumptech.glide.d.M(create);
                        smoothButton.setOnClickListener(new ViewOnClickListenerC1955c(activity2, nativeGetDeveloperClaimReport));
                        smoothButton2.setOnClickListener(new ViewOnClickListenerC1955c(nativeGetDeveloperClaimReport, activity2));
                        m3.n.f22910i.show();
                        com.bumptech.glide.d.b(m3.n.f22910i, activity2, false);
                        return;
                    }
                    return;
                } catch (Throwable unused4) {
                    return;
                }
        }
    }
}
