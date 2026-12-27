package W1;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import com.google.android.gms.common.api.GoogleApiActivity;

/* loaded from: classes.dex */
public final class q implements DialogInterface.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f3909k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Intent f3910l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f3911m;

    public /* synthetic */ q(Intent intent, Object obj, int i6) {
        this.f3909k = i6;
        this.f3910l = intent;
        this.f3911m = obj;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [V1.f, java.lang.Object] */
    public final void a() {
        switch (this.f3909k) {
            case 0:
                Intent intent = this.f3910l;
                if (intent != null) {
                    ((GoogleApiActivity) this.f3911m).startActivityForResult(intent, 2);
                    return;
                }
                return;
            default:
                Intent intent2 = this.f3910l;
                if (intent2 != null) {
                    this.f3911m.b(intent2, 2);
                    return;
                }
                return;
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i6) {
        try {
            a();
        } catch (ActivityNotFoundException unused) {
            Build.FINGERPRINT.contains("generic");
        } finally {
            dialogInterface.dismiss();
        }
    }
}
