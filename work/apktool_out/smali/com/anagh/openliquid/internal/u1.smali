.class public final synthetic Lcom/anagh/openliquid/internal/u1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/window/OnBackInvokedCallback;


# instance fields
.field public final synthetic a:Lcom/anagh/openliquid/internal/Launcher;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/Launcher;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/u1;->a:Lcom/anagh/openliquid/internal/Launcher;

    return-void
.end method


# virtual methods
.method public final onBackInvoked()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/u1;->a:Lcom/anagh/openliquid/internal/Launcher;

    sget-object v1, Lcom/anagh/openliquid/internal/Launcher;->USER_HAS_MIGRATED:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->U()V

    return-void
.end method
