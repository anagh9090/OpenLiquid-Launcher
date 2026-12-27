package i1;

import X0.h;
import X0.i;
import X0.k;
import Z0.z;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.Up;
import java.util.List;

/* loaded from: classes.dex */
public final class d implements k {

    /* renamed from: b, reason: collision with root package name */
    public static final h f21838b = new h("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme", null, h.e);

    /* renamed from: a, reason: collision with root package name */
    public final Context f21839a;

    public d(Context context) {
        this.f21839a = context.getApplicationContext();
    }

    @Override // X0.k
    public final /* bridge */ /* synthetic */ z a(Object obj, int i6, int i7, i iVar) {
        return c((Uri) obj, iVar);
    }

    @Override // X0.k
    public final boolean b(Object obj, i iVar) {
        String scheme = ((Uri) obj).getScheme();
        if (scheme != null && scheme.equals("android.resource")) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final z c(Uri uri, i iVar) {
        Context createPackageContext;
        List<String> pathSegments;
        int parseInt;
        Resources.Theme theme;
        Drawable n2;
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            Context context = this.f21839a;
            if (!authority.equals(context.getPackageName())) {
                try {
                    createPackageContext = context.createPackageContext(authority, 0);
                } catch (PackageManager.NameNotFoundException e) {
                    if (!authority.contains(context.getPackageName())) {
                        throw new IllegalArgumentException(Up.k(uri, "Failed to obtain context or unrecognized Uri format for: "), e);
                    }
                }
                pathSegments = uri.getPathSegments();
                if (pathSegments.size() != 2) {
                    List<String> pathSegments2 = uri.getPathSegments();
                    String authority2 = uri.getAuthority();
                    String str = pathSegments2.get(0);
                    String str2 = pathSegments2.get(1);
                    parseInt = createPackageContext.getResources().getIdentifier(str2, str, authority2);
                    if (parseInt == 0) {
                        parseInt = Resources.getSystem().getIdentifier(str2, str, "android");
                    }
                    if (parseInt == 0) {
                        throw new IllegalArgumentException(Up.k(uri, "Failed to find resource id for: "));
                    }
                } else if (pathSegments.size() == 1) {
                    try {
                        parseInt = Integer.parseInt(uri.getPathSegments().get(0));
                    } catch (NumberFormatException e4) {
                        throw new IllegalArgumentException(Up.k(uri, "Unrecognized Uri format: "), e4);
                    }
                } else {
                    throw new IllegalArgumentException(Up.k(uri, "Unrecognized Uri format: "));
                }
                if (!authority.equals(context.getPackageName())) {
                    theme = (Resources.Theme) iVar.c(f21838b);
                } else {
                    theme = null;
                }
                if (theme != null) {
                    n2 = android.support.v4.media.session.i.n(context, createPackageContext, parseInt, null);
                } else {
                    n2 = android.support.v4.media.session.i.n(context, context, parseInt, theme);
                }
                if (n2 != null) {
                    return null;
                }
                return new c(n2, 0);
            }
            createPackageContext = context;
            pathSegments = uri.getPathSegments();
            if (pathSegments.size() != 2) {
            }
            if (!authority.equals(context.getPackageName())) {
            }
            if (theme != null) {
            }
            if (n2 != null) {
            }
        } else {
            throw new IllegalStateException("Package name for " + uri + " is null or empty");
        }
    }
}
