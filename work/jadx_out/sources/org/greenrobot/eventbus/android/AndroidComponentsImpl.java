package org.greenrobot.eventbus.android;

import com.bumptech.glide.manager.d;
import com.bumptech.glide.manager.e;

/* loaded from: classes.dex */
public class AndroidComponentsImpl {

    /* renamed from: c, reason: collision with root package name */
    public static final AndroidComponentsImpl f23357c;

    /* renamed from: a, reason: collision with root package name */
    public final d f23358a;

    /* renamed from: b, reason: collision with root package name */
    public final e f23359b;

    static {
        AndroidComponentsImpl androidComponentsImpl = null;
        if (com.bumptech.glide.e.K()) {
            try {
                androidComponentsImpl = (AndroidComponentsImpl) AndroidComponentsImpl.class.getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
            }
        }
        f23357c = androidComponentsImpl;
    }

    public AndroidComponentsImpl() {
        d dVar = new d(13);
        e eVar = new e(13);
        this.f23358a = dVar;
        this.f23359b = eVar;
    }
}
