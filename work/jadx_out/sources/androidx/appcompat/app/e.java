package androidx.appcompat.app;

import android.content.DialogInterface;
import android.media.MediaCodec;
import android.os.Binder;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.media.MediaBrowserServiceCompat;
import com.google.android.gms.internal.ads.Ct;
import com.google.android.gms.internal.ads.GE;
import com.google.android.gms.internal.ads.HE;
import com.luutinhit.launcher6.testing.MemoryTracker;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Objects;

/* loaded from: classes.dex */
public final class e extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4888a = 0;

    /* renamed from: b, reason: collision with root package name */
    public Object f4889b;

    public /* synthetic */ e() {
    }

    private final void a(Message message) {
        GE ge;
        HE he = (HE) this.f4889b;
        int i6 = message.what;
        if (i6 != 0) {
            if (i6 != 1) {
                ge = null;
                if (i6 != 2) {
                    if (i6 != 3) {
                        Ct.r(he.f8561n, new IllegalStateException(String.valueOf(message.what)));
                    } else {
                        try {
                            he.f8558k.setParameters((Bundle) message.obj);
                        } catch (RuntimeException e) {
                            Ct.r(he.f8561n, e);
                        }
                    }
                } else {
                    he.f8562o.c();
                }
            } else {
                ge = (GE) message.obj;
                int i7 = ge.f8313a;
                MediaCodec.CryptoInfo cryptoInfo = ge.f8315c;
                long j6 = ge.f8316d;
                int i8 = ge.e;
                try {
                    synchronized (HE.f8557r) {
                        he.f8558k.queueSecureInputBuffer(i7, 0, cryptoInfo, j6, i8);
                    }
                } catch (RuntimeException e4) {
                    Ct.r(he.f8561n, e4);
                }
            }
        } else {
            ge = (GE) message.obj;
            try {
                he.f8558k.queueInputBuffer(ge.f8313a, 0, ge.f8314b, ge.f8316d, ge.e);
            } catch (RuntimeException e6) {
                Ct.r(he.f8561n, e6);
            }
        }
        if (ge != null) {
            ArrayDeque arrayDeque = HE.f8556q;
            synchronized (arrayDeque) {
                arrayDeque.add(ge);
            }
        }
    }

    public void b(Runnable runnable) {
        if (Thread.currentThread() == getLooper().getThread()) {
            runnable.run();
        } else {
            post(runnable);
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        switch (this.f4888a) {
            case 0:
                int i6 = message.what;
                if (i6 != -3 && i6 != -2 && i6 != -1) {
                    if (i6 == 1) {
                        ((DialogInterface) message.obj).dismiss();
                        return;
                    }
                    return;
                }
                ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) ((WeakReference) this.f4889b).get(), message.what);
                return;
            case 1:
                Bundle data = message.getData();
                int i7 = message.what;
                f5.h hVar = (f5.h) this.f4889b;
                switch (i7) {
                    case 1:
                        Bundle bundle = data.getBundle("data_root_hints");
                        android.support.v4.media.session.i.k(bundle);
                        String string = data.getString("data_package_name");
                        int i8 = data.getInt("data_calling_pid");
                        int i9 = data.getInt("data_calling_uid");
                        I0.j jVar = new I0.j(24, message.replyTo);
                        MediaBrowserServiceCompat mediaBrowserServiceCompat = (MediaBrowserServiceCompat) hVar.f21401l;
                        if (string != null) {
                            for (String str : mediaBrowserServiceCompat.getPackageManager().getPackagesForUid(i9)) {
                                if (str.equals(string)) {
                                    mediaBrowserServiceCompat.f6322m.b(new androidx.media.f(hVar, jVar, string, i8, i9, bundle, 0));
                                    return;
                                }
                            }
                        }
                        throw new IllegalArgumentException("Package/uid mismatch: uid=" + i9 + " package=" + string);
                    case 2:
                        ((MediaBrowserServiceCompat) hVar.f21401l).f6322m.b(new androidx.media.g(hVar, new I0.j(24, message.replyTo), 0));
                        return;
                    case 3:
                        Bundle bundle2 = data.getBundle("data_options");
                        android.support.v4.media.session.i.k(bundle2);
                        String string2 = data.getString("data_media_item_id");
                        IBinder binder = data.getBinder("data_callback_token");
                        ((MediaBrowserServiceCompat) hVar.f21401l).f6322m.b(new R0.o((Object) hVar, (Object) new I0.j(24, message.replyTo), (Serializable) string2, (Object) binder, (Object) bundle2, 1));
                        return;
                    case 4:
                        String string3 = data.getString("data_media_item_id");
                        IBinder binder2 = data.getBinder("data_callback_token");
                        ((MediaBrowserServiceCompat) hVar.f21401l).f6322m.b(new androidx.media.h(hVar, new I0.j(24, message.replyTo), string3, binder2));
                        return;
                    case 5:
                        String string4 = data.getString("data_media_item_id");
                        c.d dVar = (c.d) data.getParcelable("data_result_receiver");
                        I0.j jVar2 = new I0.j(24, message.replyTo);
                        hVar.getClass();
                        if (!TextUtils.isEmpty(string4) && dVar != null) {
                            ((MediaBrowserServiceCompat) hVar.f21401l).f6322m.b(new androidx.media.i(hVar, jVar2, string4, dVar));
                            return;
                        }
                        return;
                    case 6:
                        Bundle bundle3 = data.getBundle("data_root_hints");
                        android.support.v4.media.session.i.k(bundle3);
                        ((MediaBrowserServiceCompat) hVar.f21401l).f6322m.b(new androidx.media.f(hVar, new I0.j(24, message.replyTo), data.getString("data_package_name"), data.getInt("data_calling_pid"), data.getInt("data_calling_uid"), bundle3, 1));
                        return;
                    case 7:
                        ((MediaBrowserServiceCompat) hVar.f21401l).f6322m.b(new androidx.media.g(hVar, new I0.j(24, message.replyTo), 1));
                        return;
                    case 8:
                        Bundle bundle4 = data.getBundle("data_search_extras");
                        android.support.v4.media.session.i.k(bundle4);
                        String string5 = data.getString("data_search_query");
                        c.d dVar2 = (c.d) data.getParcelable("data_result_receiver");
                        I0.j jVar3 = new I0.j(24, message.replyTo);
                        hVar.getClass();
                        if (!TextUtils.isEmpty(string5) && dVar2 != null) {
                            ((MediaBrowserServiceCompat) hVar.f21401l).f6322m.b(new androidx.media.i(hVar, jVar3, string5, bundle4, dVar2));
                            return;
                        }
                        return;
                    case 9:
                        Bundle bundle5 = data.getBundle("data_custom_action_extras");
                        android.support.v4.media.session.i.k(bundle5);
                        String string6 = data.getString("data_custom_action");
                        c.d dVar3 = (c.d) data.getParcelable("data_result_receiver");
                        I0.j jVar4 = new I0.j(24, message.replyTo);
                        hVar.getClass();
                        if (!TextUtils.isEmpty(string6) && dVar3 != null) {
                            ((MediaBrowserServiceCompat) hVar.f21401l).f6322m.b(new androidx.media.h(hVar, jVar4, string6, bundle5, dVar3));
                            return;
                        }
                        return;
                    default:
                        message.toString();
                        return;
                }
            case 2:
                a(message);
                return;
            default:
                int i10 = message.what;
                int i11 = 1;
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 == 3) {
                            MemoryTracker memoryTracker = (MemoryTracker) this.f4889b;
                            synchronized (memoryTracker.f19148n) {
                                try {
                                    Debug.MemoryInfo[] processMemoryInfo = memoryTracker.f19150p.getProcessMemoryInfo(memoryTracker.f19147m);
                                    int i12 = 0;
                                    while (true) {
                                        if (i12 < processMemoryInfo.length) {
                                            Debug.MemoryInfo memoryInfo = processMemoryInfo[i12];
                                            if (i12 > memoryTracker.f19146l.size()) {
                                                Objects.toString(memoryInfo);
                                            } else {
                                                long intValue = ((Long) memoryTracker.f19146l.get(i12)).intValue();
                                                v3.c cVar = (v3.c) memoryTracker.f19145k.get(intValue);
                                                int i13 = cVar.g + i11;
                                                long[] jArr = cVar.f24390d;
                                                int length = i13 % jArr.length;
                                                cVar.g = length;
                                                long totalPss = memoryInfo.getTotalPss();
                                                cVar.f24388b = totalPss;
                                                jArr[length] = totalPss;
                                                long[] jArr2 = cVar.e;
                                                int i14 = cVar.g;
                                                long totalPrivateDirty = memoryInfo.getTotalPrivateDirty();
                                                cVar.f24389c = totalPrivateDirty;
                                                jArr2[i14] = totalPrivateDirty;
                                                long j6 = cVar.f24388b;
                                                if (j6 > cVar.f24391f) {
                                                    cVar.f24391f = j6;
                                                }
                                                if (totalPrivateDirty > cVar.f24391f) {
                                                    cVar.f24391f = totalPrivateDirty;
                                                }
                                                if (j6 == 0) {
                                                    memoryTracker.f19145k.remove(intValue);
                                                }
                                                i12++;
                                                i11 = 1;
                                            }
                                        }
                                    }
                                    for (int size = memoryTracker.f19146l.size() - 1; size >= 0; size--) {
                                        if (memoryTracker.f19145k.get(((Long) memoryTracker.f19146l.get(size)).intValue()) == null) {
                                            memoryTracker.f19146l.remove(size);
                                            memoryTracker.b();
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            ((MemoryTracker) this.f4889b).f19149o.removeMessages(3);
                            ((MemoryTracker) this.f4889b).f19149o.sendEmptyMessageDelayed(3, 5000L);
                            return;
                        }
                        return;
                    }
                    ((MemoryTracker) this.f4889b).f19149o.removeMessages(3);
                    return;
                }
                ((MemoryTracker) this.f4889b).f19149o.removeMessages(3);
                ((MemoryTracker) this.f4889b).f19149o.sendEmptyMessage(3);
                return;
        }
    }

    @Override // android.os.Handler
    public boolean sendMessageAtTime(Message message, long j6) {
        switch (this.f4888a) {
            case 1:
                Bundle data = message.getData();
                data.setClassLoader(android.support.v4.media.e.class.getClassLoader());
                data.putInt("data_calling_uid", Binder.getCallingUid());
                data.putInt("data_calling_pid", Binder.getCallingPid());
                return super.sendMessageAtTime(message, j6);
            default:
                return super.sendMessageAtTime(message, j6);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(HE he, Looper looper) {
        super(looper);
        this.f4889b = he;
    }

    public e(MemoryTracker memoryTracker) {
        this.f4889b = memoryTracker;
    }

    public e(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
        this.f4889b = new f5.h(24, mediaBrowserServiceCompat);
    }
}
