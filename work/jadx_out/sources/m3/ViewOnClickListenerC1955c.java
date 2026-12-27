package m3;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import com.luutinhit.launcher6.core.NativeSecurityVault;

/* renamed from: m3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC1955c implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f22827k = 0;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f22828l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Activity f22829m;

    public /* synthetic */ ViewOnClickListenerC1955c(Activity activity, String str) {
        this.f22829m = activity;
        this.f22828l = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        String str2;
        switch (this.f22827k) {
            case 0:
                Activity activity = this.f22829m;
                String str3 = this.f22828l;
                String str4 = "";
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) activity.getSystemService("clipboard");
                    if (clipboardManager != null) {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText("Certificate", str3.replaceAll("<[^>]*>", "")));
                        if (NativeSecurityVault.f17965a) {
                            str4 = NativeSecurityVault.nativeGetToastCopiedMsg();
                        }
                        if (!TextUtils.isEmpty(str4)) {
                            Toast.makeText(activity, str4, 1).show();
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                String str5 = this.f22828l;
                Activity activity2 = this.f22829m;
                try {
                    if (!NativeSecurityVault.f17965a) {
                        str = "";
                    } else {
                        str = NativeSecurityVault.nativeGetDeveloperEmail();
                    }
                    if (!NativeSecurityVault.f17965a) {
                        str2 = "";
                    } else {
                        str2 = NativeSecurityVault.nativeGetEmailSubject();
                    }
                    if (!TextUtils.isEmpty(str)) {
                        String replaceAll = str5.replaceAll("<[^>]*>", "");
                        Intent intent = new Intent("android.intent.action.SENDTO");
                        intent.setData(Uri.parse("mailto:" + str));
                        intent.putExtra("android.intent.extra.SUBJECT", str2);
                        intent.putExtra("android.intent.extra.TEXT", replaceAll);
                        activity2.startActivity(Intent.createChooser(intent, ""));
                        return;
                    }
                    return;
                } catch (Throwable unused2) {
                    return;
                }
        }
    }

    public /* synthetic */ ViewOnClickListenerC1955c(String str, Activity activity) {
        this.f22828l = str;
        this.f22829m = activity;
    }
}
