package android.support.v4.media;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import android.support.v4.media.session.i;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class a extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f4724a;

    /* renamed from: b, reason: collision with root package name */
    public WeakReference f4725b;

    public a(b bVar) {
        this.f4724a = new WeakReference(bVar);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        WeakReference weakReference = this.f4725b;
        if (weakReference != null && weakReference.get() != null) {
            WeakReference weakReference2 = this.f4724a;
            if (weakReference2.get() != null) {
                Bundle data = message.getData();
                i.k(data);
                b bVar = (b) weakReference2.get();
                Messenger messenger = (Messenger) this.f4725b.get();
                try {
                    int i6 = message.what;
                    if (i6 != 1) {
                        if (i6 != 2) {
                            if (i6 != 3) {
                                message.toString();
                                return;
                            }
                            i.k(data.getBundle("data_options"));
                            i.k(data.getBundle("data_notify_children_changed_options"));
                            String string = data.getString("data_media_item_id");
                            data.getParcelableArrayList("data_media_item_list");
                            if (bVar.g == messenger) {
                                if (bVar.e.get(string) == null) {
                                    int i7 = e.f4732b;
                                    return;
                                }
                                throw new ClassCastException();
                            }
                            return;
                        }
                        bVar.getClass();
                        return;
                    }
                    i.k(data.getBundle("data_root_hints"));
                    data.getString("data_media_item_id");
                    bVar.getClass();
                } catch (BadParcelableException unused) {
                    if (message.what == 1) {
                        bVar.getClass();
                    }
                }
            }
        }
    }
}
