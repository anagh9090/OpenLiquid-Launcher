package k4;

import android.support.v4.media.session.i;
import h4.InterfaceC1795b;
import java.util.concurrent.atomic.AtomicReference;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: k4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1870a implements InterfaceC1795b {

    /* renamed from: k, reason: collision with root package name */
    public static final EnumC1870a f22095k;

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ EnumC1870a[] f22096l;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Enum, k4.a] */
    static {
        ?? r12 = new Enum("DISPOSED", 0);
        f22095k = r12;
        f22096l = new EnumC1870a[]{r12};
    }

    public static void a(AtomicReference atomicReference) {
        InterfaceC1795b interfaceC1795b;
        InterfaceC1795b interfaceC1795b2 = (InterfaceC1795b) atomicReference.get();
        EnumC1870a enumC1870a = f22095k;
        if (interfaceC1795b2 != enumC1870a && (interfaceC1795b = (InterfaceC1795b) atomicReference.getAndSet(enumC1870a)) != enumC1870a && interfaceC1795b != null) {
            interfaceC1795b.b();
        }
    }

    public static boolean c(InterfaceC1795b interfaceC1795b) {
        if (interfaceC1795b == f22095k) {
            return true;
        }
        return false;
    }

    public static boolean d(AtomicReference atomicReference, InterfaceC1795b interfaceC1795b) {
        while (true) {
            InterfaceC1795b interfaceC1795b2 = (InterfaceC1795b) atomicReference.get();
            if (interfaceC1795b2 == f22095k) {
                if (interfaceC1795b != null) {
                    interfaceC1795b.b();
                    return false;
                }
                return false;
            }
            while (!atomicReference.compareAndSet(interfaceC1795b2, interfaceC1795b)) {
                if (atomicReference.get() != interfaceC1795b2) {
                    break;
                }
            }
            return true;
        }
    }

    public static boolean f(AtomicReference atomicReference, InterfaceC1795b interfaceC1795b) {
        while (!atomicReference.compareAndSet(null, interfaceC1795b)) {
            if (atomicReference.get() != null) {
                interfaceC1795b.b();
                if (atomicReference.get() != f22095k) {
                    i.w(new IllegalStateException("Disposable already set!"));
                    return false;
                }
                return false;
            }
        }
        return true;
    }

    public static EnumC1870a valueOf(String str) {
        return (EnumC1870a) Enum.valueOf(EnumC1870a.class, str);
    }

    public static EnumC1870a[] values() {
        return (EnumC1870a[]) f22096l.clone();
    }

    @Override // h4.InterfaceC1795b
    public final boolean e() {
        return true;
    }

    @Override // h4.InterfaceC1795b
    public final void b() {
    }
}
