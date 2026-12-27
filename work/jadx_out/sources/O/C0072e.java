package O;

import android.content.ClipData;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Base64;
import android.view.ContentInfo;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C1161r7;
import com.google.android.gms.internal.ads.Up;
import java.io.ByteArrayOutputStream;
import java.util.Locale;
import org.json.JSONObject;

/* renamed from: O.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0072e implements InterfaceC0071d, InterfaceC0073f {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2243k;

    /* renamed from: l, reason: collision with root package name */
    public Object f2244l;

    /* renamed from: m, reason: collision with root package name */
    public int f2245m;

    /* renamed from: n, reason: collision with root package name */
    public int f2246n;

    /* renamed from: o, reason: collision with root package name */
    public Parcelable f2247o;

    /* renamed from: p, reason: collision with root package name */
    public Object f2248p;

    public /* synthetic */ C0072e() {
        this.f2243k = 0;
    }

    public JSONObject a() {
        String str;
        String encodeToString;
        ApplicationInfo applicationInfo = (ApplicationInfo) this.f2247o;
        Context context = (Context) this.f2244l;
        JSONObject jSONObject = new JSONObject();
        try {
            String str2 = applicationInfo.packageName;
            com.google.android.gms.ads.internal.util.F f6 = com.google.android.gms.ads.internal.util.J.f6997l;
            Context context2 = c2.b.a(context).f1829l;
            jSONObject.put("name", context2.getPackageManager().getApplicationLabel(context2.getPackageManager().getApplicationInfo(str2, 0)));
        } catch (PackageManager.NameNotFoundException unused) {
        }
        jSONObject.put("packageName", applicationInfo.packageName);
        com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
        Drawable drawable = null;
        try {
            str = com.google.android.gms.ads.internal.util.J.E(context);
        } catch (RemoteException unused2) {
            str = null;
        }
        jSONObject.put("adMobAppId", str);
        boolean isEmpty = ((String) this.f2248p).isEmpty();
        int i6 = this.f2246n;
        int i7 = this.f2245m;
        if (isEmpty) {
            try {
                K0.f a6 = c2.b.a(context);
                String str3 = applicationInfo.packageName;
                Context context3 = a6.f1829l;
                ApplicationInfo applicationInfo2 = context3.getPackageManager().getApplicationInfo(str3, 0);
                context3.getPackageManager().getApplicationLabel(applicationInfo2);
                drawable = context3.getPackageManager().getApplicationIcon(applicationInfo2);
            } catch (PackageManager.NameNotFoundException unused3) {
            }
            if (drawable == null) {
                encodeToString = "";
            } else {
                drawable.setBounds(0, 0, i7, i6);
                Bitmap createBitmap = Bitmap.createBitmap(i7, i6, Bitmap.Config.ARGB_8888);
                drawable.draw(new Canvas(createBitmap));
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                createBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                encodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            }
            this.f2248p = encodeToString;
        }
        if (!((String) this.f2248p).isEmpty()) {
            jSONObject.put("icon", (String) this.f2248p);
            jSONObject.put("iconWidthPx", i7);
            jSONObject.put("iconHeightPx", i6);
        }
        return jSONObject;
    }

    @Override // O.InterfaceC0071d
    public C0074g b() {
        return new C0074g(new C0072e(this));
    }

    @Override // O.InterfaceC0073f
    public ClipData e() {
        return (ClipData) this.f2244l;
    }

    @Override // O.InterfaceC0073f
    public int i() {
        return this.f2246n;
    }

    @Override // O.InterfaceC0073f
    public ContentInfo k() {
        return null;
    }

    @Override // O.InterfaceC0071d
    public void n(Bundle bundle) {
        this.f2248p = bundle;
    }

    @Override // O.InterfaceC0071d
    public void o(Uri uri) {
        this.f2247o = uri;
    }

    @Override // O.InterfaceC0073f
    public int r() {
        return this.f2245m;
    }

    @Override // O.InterfaceC0071d
    public void s(int i6) {
        this.f2246n = i6;
    }

    public String toString() {
        String str;
        String valueOf;
        String str2;
        switch (this.f2243k) {
            case 1:
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(((ClipData) this.f2244l).getDescription());
                sb.append(", source=");
                int i6 = this.f2245m;
                if (i6 != 0) {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            if (i6 != 3) {
                                if (i6 != 4) {
                                    if (i6 != 5) {
                                        str = String.valueOf(i6);
                                    } else {
                                        str = "SOURCE_PROCESS_TEXT";
                                    }
                                } else {
                                    str = "SOURCE_AUTOFILL";
                                }
                            } else {
                                str = "SOURCE_DRAG_AND_DROP";
                            }
                        } else {
                            str = "SOURCE_INPUT_METHOD";
                        }
                    } else {
                        str = "SOURCE_CLIPBOARD";
                    }
                } else {
                    str = "SOURCE_APP";
                }
                sb.append(str);
                sb.append(", flags=");
                int i7 = this.f2246n;
                if ((i7 & 1) != 0) {
                    valueOf = "FLAG_CONVERT_TO_PLAIN_TEXT";
                } else {
                    valueOf = String.valueOf(i7);
                }
                sb.append(valueOf);
                String str3 = "";
                Uri uri = (Uri) this.f2247o;
                if (uri == null) {
                    str2 = "";
                } else {
                    str2 = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str2);
                if (((Bundle) this.f2248p) != null) {
                    str3 = ", hasExtras";
                }
                return Up.q(sb, str3, "}");
            default:
                return super.toString();
        }
    }

    public C0072e(Context context) {
        this.f2243k = 2;
        this.f2248p = "";
        this.f2244l = context;
        this.f2247o = context.getApplicationInfo();
        C1161r7 c1161r7 = AbstractC1293u7.l8;
        B1.r rVar = B1.r.f441d;
        this.f2245m = ((Integer) rVar.f444c.a(c1161r7)).intValue();
        this.f2246n = ((Integer) rVar.f444c.a(AbstractC1293u7.m8)).intValue();
    }

    public C0072e(C0072e c0072e) {
        this.f2243k = 1;
        ClipData clipData = (ClipData) c0072e.f2244l;
        clipData.getClass();
        this.f2244l = clipData;
        int i6 = c0072e.f2245m;
        if (i6 < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException("source is out of range of [0, 5] (too low)");
        }
        if (i6 <= 5) {
            this.f2245m = i6;
            int i7 = c0072e.f2246n;
            if ((i7 & 1) == i7) {
                this.f2246n = i7;
                this.f2247o = (Uri) c0072e.f2247o;
                this.f2248p = (Bundle) c0072e.f2248p;
                return;
            } else {
                throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i7) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
            }
        }
        Locale locale2 = Locale.US;
        throw new IllegalArgumentException("source is out of range of [0, 5] (too high)");
    }
}
