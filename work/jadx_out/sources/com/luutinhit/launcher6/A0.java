package com.luutinhit.launcher6;

import android.graphics.Bitmap;
import com.luutinhit.launcher6.core.LiquidGlassView;
import java.lang.ref.WeakReference;
import m3.C1957e;

/* loaded from: classes.dex */
public final /* synthetic */ class A0 implements InterfaceC1587j0 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f16477k;

    public /* synthetic */ A0(Object obj) {
        this.f16477k = obj;
    }

    public void a(Bitmap bitmap, int i6, int i7) {
        Launcher launcher;
        LiquidGlassView liquidGlassView;
        String str = Folder.f16829l0;
        Folder folder = (Folder) ((WeakReference) this.f16477k).get();
        if (folder != null && ((launcher = folder.f16871q) == null || !launcher.isDestroyed())) {
            if (!folder.isAttachedToWindow()) {
                Bitmap bitmap2 = folder.f16880z;
                if (bitmap2 != null && bitmap2 != bitmap && !bitmap2.isRecycled()) {
                    folder.f16880z.recycle();
                }
                folder.f16880z = bitmap;
                folder.f16832A = i6;
                folder.f16833B = i7;
                return;
            }
            if (folder.f16844M != 0 && (liquidGlassView = folder.f16876v) != null) {
                liquidGlassView.R(bitmap, 0, 0, true, i6, i7);
                C1957e c1957e = folder.f16878x;
                if (c1957e != null) {
                    c1957e.f(bitmap, 0, 0, i6, i7);
                    return;
                }
                return;
            }
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
                return;
            }
            return;
        }
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1587j0
    public void b() {
        Folder folder = (Folder) this.f16477k;
        if (folder.f16876v != null && folder.isAttachedToWindow()) {
            folder.f16876v.invalidate();
        }
    }
}
