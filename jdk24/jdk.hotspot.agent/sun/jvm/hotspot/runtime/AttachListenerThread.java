/*
 * Copyright (c) 2023, Alibaba Group Holding Limited. All Rights Reserved.
 * ORACLE PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 */

package sun.jvm.hotspot.runtime;

import java.io.*;

import sun.jvm.hotspot.debugger.Address;

public class AttachListenerThread extends JavaThread {

  public AttachListenerThread (Address addr) {
    super(addr);
  }

  public boolean isJavaThread() { return false; }

  public boolean isAttachListenerThread() { return true; }

}
