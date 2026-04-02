package com.google.android.gms.tasks;

import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public abstract class Task {
    public abstract Task addOnCanceledListener(OnCanceledListener onCanceledListener);

    public abstract Task addOnCanceledListener(Executor executor, OnCanceledListener onCanceledListener);

    public abstract Task addOnCompleteListener(OnCompleteListener onCompleteListener);

    public abstract Task addOnCompleteListener(Executor executor, OnCompleteListener onCompleteListener);

    public abstract Task addOnFailureListener(OnFailureListener onFailureListener);

    public abstract Task addOnFailureListener(Executor executor, OnFailureListener onFailureListener);

    public abstract Task addOnSuccessListener(Executor executor, OnSuccessListener onSuccessListener);

    public abstract Task continueWith(Executor executor, Continuation continuation);

    public abstract Task continueWithTask(Executor executor, Continuation continuation);

    public abstract Exception getException();

    public abstract Object getResult();

    public abstract boolean isCanceled();

    public abstract boolean isComplete();

    public abstract boolean isSuccessful();

    public abstract Task onSuccessTask(SuccessContinuation successContinuation);

    public abstract Task onSuccessTask(Executor executor, SuccessContinuation successContinuation);
}
