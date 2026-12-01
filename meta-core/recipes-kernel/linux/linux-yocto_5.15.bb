KBRANCH ?= "v5.15/standard/base"

# nooelint: oelint.file.requirenotfound
require recipes-kernel/linux/linux-yocto.inc
# nooelint: oelint.file.requirenotfound
require recipes-kernel/linux/cve-exclusion_5.15.inc

# board specific branches
KBRANCH:qemuarm ?= "v5.15/standard/arm-versatile-926ejs"
KBRANCH:qemuarm64 ?= "v5.15/standard/qemuarm64"
KBRANCH:qemumips ?= "v5.15/standard/mti-malta32"
KBRANCH:qemuppc ?= "v5.15/standard/qemuppc"
KBRANCH:qemuriscv64 ?= "v5.15/standard/base"
KBRANCH:qemuriscv32 ?= "v5.15/standard/base"
KBRANCH:qemux86 ?= "v5.15/standard/base"
KBRANCH:qemux86-64 ?= "v5.15/standard/base"
KBRANCH:qemumips64 ?= "v5.15/standard/mti-malta64"

SRCREV_machine:qemuarm ?= "4ebc42dbdb1bf1654f648e8220f29122fc6eb26a"
SRCREV_machine:qemuarm64 ?= "459ebdae66ffc3527ef9cc457930e9b621b190b4"
SRCREV_machine:qemumips ?= "cc7f5cdb88803ba90c28e24e76e57deba0e9b2b9"
SRCREV_machine:qemuppc ?= "f73bb3bdc83e2c0bdb61161f42bd673d50e1c8fb"
SRCREV_machine:qemuriscv64 ?= "aec0bf086d9b5bb7f28e1cd6bc61fdf19c298181"
SRCREV_machine:qemuriscv32 ?= "aec0bf086d9b5bb7f28e1cd6bc61fdf19c298181"
SRCREV_machine:qemux86 ?= "aec0bf086d9b5bb7f28e1cd6bc61fdf19c298181"
SRCREV_machine:qemux86-64 ?= "aec0bf086d9b5bb7f28e1cd6bc61fdf19c298181"
SRCREV_machine:qemumips64 ?= "0dd6a97e2e3a33ef13aa008dc12e6a865761ceb1"
SRCREV_machine ?= "aec0bf086d9b5bb7f28e1cd6bc61fdf19c298181"
SRCREV_meta ?= "cd6f93fbef125e69314f4f4ea9ca37b85da78246"

# set your preferred provider of linux-yocto to 'linux-yocto-upstream', and you'll
# get the <version>/base branch, which is pure upstream -stable, and the same
# meta SRCREV as the linux-yocto-standard builds. Select your version using the
# normal PREFERRED_VERSION settings.
BBCLASSEXTEND = "devupstream:target"
SRCREV_machine:class-devupstream ?= "c86c4726e7f044ab73b493c6f00527aafef640cd"
PN:class-devupstream = "linux-yocto-upstream"
KBRANCH:class-devupstream = "v5.15/base"

SRC_URI = "git://git.yoctoproject.org/linux-yocto.git;protocol=https;name=machine;branch=${KBRANCH}; \
           git://git.yoctoproject.org/yocto-kernel-cache;protocol=https;type=kmeta;name=meta;branch=yocto-5.15;destsuffix=${KMETA}"

LIC_FILES_CHKSUM = "file://COPYING;md5=6bc538ed5bd9a7fc9398086aedcd7e46"
LINUX_VERSION ?= "5.15.225"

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
KERNEL_FEATURES:append = " ${@bb.utils.contains("TUNE_FEATURES", "mx32", " cfg/x32.scc", "", d)}"
KERNEL_FEATURES:append = " ${@bb.utils.contains("DISTRO_FEATURES", "ptest", " features/scsi/scsi-debug.scc", "", d)}"
KERNEL_FEATURES:append = " ${@bb.utils.contains("DISTRO_FEATURES", "ptest", " features/gpio/mockup.scc", "", d)}"
KERNEL_FEATURES:append:powerpc = " arch/powerpc/powerpc-debug.scc"
KERNEL_FEATURES:append:powerpc64 = " arch/powerpc/powerpc-debug.scc"
KERNEL_FEATURES:append:powerpc64le = " arch/powerpc/powerpc-debug.scc"

# nooelint: oelint.vars.insaneskip
INSANE_SKIP:kernel-vmlinux:qemuppc64 = "textrel"

