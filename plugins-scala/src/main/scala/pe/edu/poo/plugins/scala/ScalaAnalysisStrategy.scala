package pe.edu.poo.plugins.scala

import pe.edu.poo.api.{ExecutionContext, ProcessingException, Result, Strategy}
import pe.edu.poo.domain.{AnalysisReport, GradeBookSnapshot}
import scala.jdk.CollectionConverters.*

/** Procesador funcional en Scala 3; implementa el mismo contrato Java. */
class ScalaAnalysisStrategy extends Strategy[GradeBookSnapshot, AnalysisReport]:
  override def id(): String = "scala-functional"

  override def supports(context: ExecutionContext): Boolean =
    context.studentCount() > 1000 || context.gradeCount() > 5000

  override def execute(input: GradeBookSnapshot): Result[AnalysisReport] =
    try
      val students = input.students().asScala.toList
      val grades = students.flatMap(_.getGrades().asScala.toList)
      val scores = grades.map(_.score())
      val studentAverages = students.flatMap { student =>
        val values = student.getGrades().asScala.map(_.score()).toList
        if values.nonEmpty then Some(values.sum / values.size) else None
      }
      val approved = studentAverages.count(_ >= 11.0)
      val failed = studentAverages.count(_ < 11.0)
      val average = if scores.nonEmpty then scores.sum / scores.size else 0.0
      val highest = scores.maxOption.getOrElse(0.0)
      val lowest = scores.minOption.getOrElse(0.0)
      Result.success(new AnalysisReport(students.size, grades.size, approved, failed, average, highest, lowest))
    catch
      case ex: Exception => throw new ProcessingException("No se pudo analizar las calificaciones con Scala.", ex)
