package w3;

import android.content.ComponentName;
import android.os.Message;
import java.lang.ref.WeakReference;

/* renamed from: w3.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2200w {

    /* renamed from: c, reason: collision with root package name */
    public static final C2198u f24906c;

    /* renamed from: a, reason: collision with root package name */
    public final ComponentName f24907a;

    /* renamed from: b, reason: collision with root package name */
    public final Message f24908b;

    /* JADX WARN: Type inference failed for: r0v0, types: [w3.u, java.lang.Object] */
    static {
        ?? obj = new Object();
        obj.f24905l = new WeakReference(null);
        f24906c = obj;
    }

    public C2200w(ComponentName componentName, Message message) {
        this.f24907a = componentName;
        Message obtain = Message.obtain();
        this.f24908b = obtain;
        obtain.copyFrom(message);
    }
}
