package w3;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.SpannableString;
import android.text.style.TtsSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.editscreen.SmoothButton;
import com.luutinhit.launcherios.activity.FakeLauncher;

/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f24752a;

    /* renamed from: b, reason: collision with root package name */
    public androidx.appcompat.app.h f24753b;

    public d0(Context context) {
        this.f24752a = context;
    }

    public static void d(Context context) {
        PackageManager packageManager = context.getPackageManager();
        ComponentName componentName = new ComponentName(context, (Class<?>) FakeLauncher.class);
        packageManager.setComponentEnabledSetting(componentName, 1, 1);
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        context.startActivity(intent);
        packageManager.setComponentEnabledSetting(componentName, 2, 1);
    }

    public final void a() {
        androidx.appcompat.app.h hVar = this.f24753b;
        if (hVar != null && hVar.isShowing()) {
            this.f24753b.dismiss();
        }
        this.f24753b = null;
    }

    public final boolean b() {
        androidx.appcompat.app.h hVar = this.f24753b;
        if (hVar != null && hVar.isShowing()) {
            return true;
        }
        return false;
    }

    public final void c() {
        Context context = this.f24752a;
        try {
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.HOME");
            e(context.getPackageManager().resolveActivity(intent, 0));
        } catch (Throwable unused) {
            d(context);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(ResolveInfo resolveInfo) {
        Intent intent;
        String str;
        int i6 = 17;
        Context context = this.f24752a;
        try {
            String string = context.getString(R.string.app_name);
            if (context.getPackageManager().resolveActivity(new Intent("android.settings.HOME_SETTINGS"), 0) == null) {
                String string2 = context.getString(R.string.change_default_home_dialog_body, string);
                intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", resolveInfo.activityInfo.packageName, null));
                str = string2;
            } else {
                Intent intent2 = new Intent("android.settings.HOME_SETTINGS");
                SpannableString spannableString = new SpannableString(context.getString(R.string.change_default_home_dialog_body, string));
                spannableString.setSpan(new TtsSpan.TextBuilder(context.getString(R.string.change_default_home_dialog_body, string)).build(), 0, spannableString.length(), 18);
                intent = intent2;
                str = spannableString;
            }
            View inflate = LayoutInflater.from(context).inflate(R.layout.dialog_set_default_launcher, (ViewGroup) null);
            LinearLayoutRound linearLayoutRound = (LinearLayoutRound) inflate.findViewById(R.id.dialog_root);
            TextView textView = (TextView) inflate.findViewById(R.id.dialog_set_default_app_name);
            TextView textView2 = (TextView) inflate.findViewById(R.id.dialog_set_default_title);
            SmoothButton smoothButton = (SmoothButton) inflate.findViewById(R.id.dialog_set_default_button_negative);
            SmoothButton smoothButton2 = (SmoothButton) inflate.findViewById(R.id.dialog_set_default_button_positive);
            boolean F4 = com.bumptech.glide.d.F(context);
            com.bumptech.glide.d.a0(linearLayoutRound, F4);
            com.bumptech.glide.d.f0(textView, F4);
            com.bumptech.glide.d.c0(textView2, F4);
            com.bumptech.glide.d.X(smoothButton, F4);
            com.bumptech.glide.d.d0(smoothButton2, F4);
            textView2.setText(str);
            a();
            E1.h hVar = new E1.h(context);
            androidx.appcompat.app.d dVar = (androidx.appcompat.app.d) hVar.f1071l;
            dVar.f4885k = inflate;
            dVar.f4881f = true;
            androidx.appcompat.app.h f6 = hVar.f();
            this.f24753b = f6;
            com.bumptech.glide.d.M(f6);
            this.f24753b.setOnDismissListener(new H3.b(4, this));
            smoothButton.setOnClickListener(new C3.b(17, this));
            smoothButton2.setOnClickListener(new B3.w(i6, this, intent));
            androidx.appcompat.app.h hVar2 = this.f24753b;
            if (hVar2 != null) {
                hVar2.show();
                com.bumptech.glide.d.b(this.f24753b, context, false);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
