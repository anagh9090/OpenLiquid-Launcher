package s0;

import android.os.IInterface;
import android.os.RemoteCallbackList;
import androidx.room.MultiInstanceInvalidationService;

/* renamed from: s0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RemoteCallbackListC2109k extends RemoteCallbackList {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MultiInstanceInvalidationService f23939a;

    public RemoteCallbackListC2109k(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f23939a = multiInstanceInvalidationService;
    }

    @Override // android.os.RemoteCallbackList
    public final void onCallbackDied(IInterface iInterface, Object obj) {
        I4.d.e((InterfaceC2104f) iInterface, "callback");
        I4.d.e(obj, "cookie");
        this.f23939a.f6500l.remove((Integer) obj);
    }
}
