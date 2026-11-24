KBRANCH ?= "v5.10/standard/base"

# nooelint: oelint.file.requirenotfound
require recipes-kernel/linux/linux-yocto.inc
# nooelint: oelint.file.requirenotfound
require recipes-kernel/linux/cve-exclusion_5.10.inc

# board specific branches
KBRANCH:qemuarm ?= "v5.10/standard/arm-versatile-926ejs"
KBRANCH:qemuarm64 ?= "v5.10/standard/qemuarm64"
KBRANCH:qemumips ?= "v5.10/standard/mti-malta32"
KBRANCH:qemuppc ?= "v5.10/standard/qemuppc"
KBRANCH:qemuriscv64 ?= "v5.10/standard/base"
KBRANCH:qemuriscv32 ?= "v5.10/standard/base"
KBRANCH:qemux86 ?= "v5.10/standard/base"
KBRANCH:qemux86-64 ?= "v5.10/standard/base"
KBRANCH:qemumips64 ?= "v5.10/standard/mti-malta64"

SRCREV_machine:qemuarm ?= "57f367d98a1eebf87ed5275674c202ba809d6a1e"
SRCREV_machine:qemuarm64 ?= "f996bbb1731097ebfc811cd1e46392a575a7ac34"
SRCREV_machine:qemumips ?= "fae431720395505fe63c808ab5d021dd94358467"
SRCREV_machine:qemuppc ?= "08b1d647f8078bff799f9c3d75e59116090bc6e4"
SRCREV_machine:qemuriscv64 ?= "70237dc7da6fb47cfd2fc4963d4fdc3d90b1abff"
SRCREV_machine:qemuriscv32 ?= "70237dc7da6fb47cfd2fc4963d4fdc3d90b1abff"
SRCREV_machine:qemux86 ?= "70237dc7da6fb47cfd2fc4963d4fdc3d90b1abff"
SRCREV_machine:qemux86-64 ?= "70237dc7da6fb47cfd2fc4963d4fdc3d90b1abff"
SRCREV_machine:qemumips64 ?= "d689f31a2ee73ca97aaac18193cb9f96f0e2d769"
SRCREV_machine ?= "70237dc7da6fb47cfd2fc4963d4fdc3d90b1abff"
SRCREV_meta ?= "1b55b2e8e840575d10f23ee0ac421c9f849f046b"

SRC_URI = "git://git.yoctoproject.org/linux-yocto.git;protocol=https;name=machine;branch=${KBRANCH}; \
           git://git.yoctoproject.org/yocto-kernel-cache;protocol=https;type=kmeta;name=meta;branch=yocto-5.10;destsuffix=${KMETA}"

LIC_FILES_CHKSUM = "file://COPYING;md5=6bc538ed5bd9a7fc9398086aedcd7e46"
LINUX_VERSION ?= "5.10.274"

DEPENDS += "${@bb.utils.contains('ARCH', 'x86', 'elfutils-native', '', d)}"
DEPENDS += "openssl-native util-linux-native"
# nooelint: oelint.vars.dependsordered
DEPENDS += "gmp-native libmpc-native"

PV = "${LINUX_VERSION}+git${SRCPV}"

KMETA = "kernel-meta"
KCONF_BSP_AUDIT_LEVEL = "1"

# nooelint: oelint.vars.mispell
KERNEL_DEVICETREE:qemuarmv5 = "versatile-pb.dtb"

COMPATIBLE_MACHINE = "^(qemuarm|qemuarmv5|qemuarm64|qemux86|qemuppc|qemuppc64|qemumips|qemumips64|qemux86-64|qemuriscv64|qemuriscv32)$"

# Functionality flags
KERNEL_EXTRA_FEATURES ?= "features/netfilter/netfilter.scc"
KERNEL_FEATURES:append = " ${KERNEL_EXTRA_FEATURES}"
KERNEL_FEATURES:append:qemuall = " cfg/virtio.scc features/drm-bochs/drm-bochs.scc"
KERNEL_FEATURES:append:qemux86 = " cfg/sound.scc cfg/paravirt_kvm.scc"
KERNEL_FEATURES:append:qemux86-64 = " cfg/sound.scc cfg/paravirt_kvm.scc"
KERNEL_FEATURES:append:powerpc = " arch/powerpc/powerpc-debug.scc"
KERNEL_FEATURES:append:powerpc64 = " arch/powerpc/powerpc-debug.scc"
KERNEL_FEATURES:append:powerpc64le = " arch/powerpc/powerpc-debug.scc"
KERNEL_FEATURES:append = " ${@bb.utils.contains("TUNE_FEATURES", "mx32", " cfg/x32.scc", "", d)}"
KERNEL_FEATURES:append = " ${@bb.utils.contains("DISTRO_FEATURES", "ptest", " features/scsi/scsi-debug.scc", "", d)}"
KERNEL_FEATURES:append = " ${@bb.utils.contains("DISTRO_FEATURES", "ptest", " features/gpio/mockup.scc", "", d)}"
