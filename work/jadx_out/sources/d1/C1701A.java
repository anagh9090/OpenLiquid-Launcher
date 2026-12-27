package d1;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.net.URL;

/* renamed from: d1.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1701A implements s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21042a;

    /* renamed from: b, reason: collision with root package name */
    public final s f21043b;

    public /* synthetic */ C1701A(s sVar, int i6) {
        this.f21042a = i6;
        this.f21043b = sVar;
    }

    @Override // d1.s
    public final r a(Object obj, int i6, int i7, X0.i iVar) {
        Uri uri;
        switch (this.f21042a) {
            case 0:
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    uri = null;
                } else if (str.charAt(0) == '/') {
                    uri = Uri.fromFile(new File(str));
                } else {
                    Uri parse = Uri.parse(str);
                    if (parse.getScheme() == null) {
                        uri = Uri.fromFile(new File(str));
                    } else {
                        uri = parse;
                    }
                }
                if (uri == null) {
                    return null;
                }
                s sVar = this.f21043b;
                if (!sVar.b(uri)) {
                    return null;
                }
                return sVar.a(uri, i6, i7, iVar);
            default:
                return this.f21043b.a(new C1715i((URL) obj), i6, i7, iVar);
        }
    }

    @Override // d1.s
    public final /* bridge */ /* synthetic */ boolean b(Object obj) {
        switch (this.f21042a) {
            case 0:
                return true;
            default:
                return true;
        }
    }
}
