package w3;

import java.util.HashSet;

/* loaded from: classes.dex */
public final class h0 extends j0 {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashSet f24772f;

    public h0(HashSet hashSet) {
        this.f24772f = hashSet;
    }

    @Override // w3.j0
    public final boolean B(String str) {
        return this.f24772f.contains(str);
    }
}
