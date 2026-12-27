package D;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final Bundle f787a;

    /* renamed from: b, reason: collision with root package name */
    public IconCompat f788b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f789c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f790d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final CharSequence f791f;
    public final PendingIntent g;

    public o(String str, PendingIntent pendingIntent) {
        IconCompat b2 = IconCompat.b(R.drawable.common_full_open_on_phone);
        Bundle bundle = new Bundle();
        this.f790d = true;
        this.f788b = b2;
        if (b2.e() == 2) {
            this.e = b2.d();
        }
        this.f791f = t.b(str);
        this.g = pendingIntent;
        this.f787a = bundle;
        this.f789c = true;
        this.f790d = true;
    }
}
