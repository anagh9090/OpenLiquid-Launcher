package Q;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* loaded from: classes.dex */
public final class f implements g {

    /* renamed from: k, reason: collision with root package name */
    public final InputContentInfo f2662k;

    public f(Object obj) {
        this.f2662k = (InputContentInfo) obj;
    }

    @Override // Q.g
    public final Object a() {
        return this.f2662k;
    }

    @Override // Q.g
    public final Uri b() {
        return this.f2662k.getContentUri();
    }

    @Override // Q.g
    public final void c() {
        this.f2662k.requestPermission();
    }

    @Override // Q.g
    public final Uri d() {
        return this.f2662k.getLinkUri();
    }

    @Override // Q.g
    public final ClipDescription getDescription() {
        return this.f2662k.getDescription();
    }

    public f(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f2662k = new InputContentInfo(uri, clipDescription, uri2);
    }
}
