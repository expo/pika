package io.github.expo.pika.ir

import org.jetbrains.kotlin.ir.declarations.IrExternalPackageFragment
import org.jetbrains.kotlin.ir.declarations.IrModuleFragment
import org.jetbrains.kotlin.ir.declarations.createEmptyExternalPackageFragment
import org.jetbrains.kotlin.name.FqName

// Kotlin 2.5.0 removed the overload that takes the module descriptor.
fun createEmptyExternalPackage(
    moduleFragment: IrModuleFragment,
    fqName: FqName
): IrExternalPackageFragment = createEmptyExternalPackageFragment(moduleFragment, fqName)
