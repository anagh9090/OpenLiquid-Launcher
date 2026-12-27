package s0;

import android.database.Cursor;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import w0.InterfaceC2175b;
import w0.InterfaceC2177d;
import w4.q;
import w4.r;
import x0.C2223c;

/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public volatile C2223c f23955a;

    /* renamed from: b, reason: collision with root package name */
    public Executor f23956b;

    /* renamed from: c, reason: collision with root package name */
    public InterfaceC2175b f23957c;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f23959f;

    /* renamed from: j, reason: collision with root package name */
    public final LinkedHashMap f23962j;

    /* renamed from: d, reason: collision with root package name */
    public final C2107i f23958d = d();
    public final LinkedHashMap g = new LinkedHashMap();

    /* renamed from: h, reason: collision with root package name */
    public final ReentrantReadWriteLock f23960h = new ReentrantReadWriteLock();

    /* renamed from: i, reason: collision with root package name */
    public final ThreadLocal f23961i = new ThreadLocal();

    public m() {
        I4.d.d(Collections.synchronizedMap(new LinkedHashMap()), "synchronizedMap(mutableMapOf())");
        this.f23962j = new LinkedHashMap();
    }

    public static Object n(Class cls, InterfaceC2175b interfaceC2175b) {
        if (cls.isInstance(interfaceC2175b)) {
            return interfaceC2175b;
        }
        if (interfaceC2175b instanceof InterfaceC2101c) {
            return n(cls, ((InterfaceC2101c) interfaceC2175b).a());
        }
        return null;
    }

    public final void a() {
        if (this.e || Looper.getMainLooper().getThread() != Thread.currentThread()) {
        } else {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public final void b() {
        if (!g().v().y() && this.f23961i.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    public final void c() {
        a();
        a();
        C2223c v5 = g().v();
        this.f23958d.c(v5);
        if (v5.z()) {
            v5.c();
        } else {
            v5.a();
        }
    }

    public abstract C2107i d();

    public abstract InterfaceC2175b e(C2100b c2100b);

    public List f(LinkedHashMap linkedHashMap) {
        I4.d.e(linkedHashMap, "autoMigrationSpecs");
        return w4.p.f24945k;
    }

    public final InterfaceC2175b g() {
        InterfaceC2175b interfaceC2175b = this.f23957c;
        if (interfaceC2175b != null) {
            return interfaceC2175b;
        }
        I4.d.i("internalOpenHelper");
        throw null;
    }

    public Set h() {
        return r.f24947k;
    }

    public Map i() {
        return q.f24946k;
    }

    public final void j() {
        g().v().j();
        if (!g().v().y()) {
            C2107i c2107i = this.f23958d;
            if (c2107i.e.compareAndSet(false, true)) {
                Executor executor = c2107i.f23928a.f23956b;
                if (executor != null) {
                    executor.execute(c2107i.f23937l);
                } else {
                    I4.d.i("internalQueryExecutor");
                    throw null;
                }
            }
        }
    }

    public final void k(C2223c c2223c) {
        C2107i c2107i = this.f23958d;
        c2107i.getClass();
        synchronized (c2107i.f23936k) {
            if (c2107i.f23932f) {
                return;
            }
            c2223c.l("PRAGMA temp_store = MEMORY;");
            c2223c.l("PRAGMA recursive_triggers='ON';");
            c2223c.l("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            c2107i.c(c2223c);
            c2107i.g = c2223c.g("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
            c2107i.f23932f = true;
        }
    }

    public final Cursor l(InterfaceC2177d interfaceC2177d) {
        a();
        b();
        return g().v().B(interfaceC2177d);
    }

    public final void m() {
        g().v().C();
    }
}
